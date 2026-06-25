"use client";

import { useEffect, useState } from "react";
import { useParams } from "next/navigation";
import SockJS from "sockjs-client";
import { Client } from "@stomp/stompjs";

const BACKEND_URL = process.env.NEXT_PUBLIC_API_URL || "http://localhost:8080";

type LatestStatus = {
  label: string;
  score: number | null;
  updated_at: number;
};

type PredictionMessage = {
  token: string;
  label: string;
  score: number;
};

export default function StreamToken() {
  const params = useParams();
  const token = params?.token as string;

  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [connected, setConnected] = useState(false);
  const [predictions, setPredictions] = useState<PredictionMessage[]>([]);

  const [latestStatus, setLatestStatus] = useState<LatestStatus>({
    label: "NORMAL",
    score: null,
    updated_at: 0,
  });

  useEffect(() => {
    if (!token) return;

    setLoading(true);
    setError("");

    const socket = new SockJS(`${BACKEND_URL}/ws`);

    const stompClient = new Client({
      webSocketFactory: () => socket as any,
      reconnectDelay: 5000,

      onConnect: () => {
        setConnected(true);
        setLoading(false);

        stompClient.subscribe(`/topic/detection/${token}`, (message) => {
          const data = JSON.parse(message.body) as PredictionMessage;

          setLatestStatus({
            label: data.label,
            score: data.score,
            updated_at: Date.now() / 1000,
          });

          setPredictions((previous) => [data, ...previous].slice(0, 10));
        });
      },

      onStompError: () => {
        setConnected(false);
        setLoading(false);
        setError("WebSocket connection failed");
      },

      onWebSocketClose: () => {
        setConnected(false);
      },
    });

    stompClient.activate();

    return () => {
      stompClient.deactivate();
    };
  }, [token]);

  const latestScore =
    latestStatus.score === null ? "Waiting..." : latestStatus.score.toFixed(2);

  return (
    <div className="container">
      <div className="section">
        <h2
          className="section-title"
          style={{
            fontSize: "2.2rem",
            marginBottom: "30px",
            color: "#1a1a1a",
          }}
        >
          Stream Analysis
        </h2>

        <div
          style={{
            marginBottom: "25px",
            padding: "20px 22px",
            background: "#e7f3ff",
            borderRadius: "10px",
            borderLeft: "5px solid #2196F3",
            boxShadow: "0 2px 8px rgba(33, 150, 243, 0.15)",
          }}
        >
          <p
            style={{
              margin: "0 0 12px 0",
              fontSize: "1.15rem",
              fontWeight: "600",
              color: "#1565c0",
            }}
          >
            <strong>Stream Token:</strong>
          </p>

          <p
            style={{
              margin: "0 0 12px 0",
              fontSize: "0.95rem",
              color: "#0d47a1",
              fontFamily: "monospace",
              background: "#fff",
              padding: "10px 12px",
              borderRadius: "5px",
              wordBreak: "break-all",
              fontWeight: "500",
            }}
          >
            {token}
          </p>

          <p
            style={{
              marginTop: "12px",
              color: "#444",
              fontSize: "1rem",
              lineHeight: "1.5",
            }}
          >
            This page receives real-time prediction results from Spring Boot
            using WebSocket.
          </p>
        </div>

        {error && (
          <div
            style={{
              padding: "18px 20px",
              background: "#ffe6e6",
              borderRadius: "10px",
              borderLeft: "5px solid #e74c3c",
              marginBottom: "25px",
              color: "#c0392b",
              fontSize: "1rem",
              fontWeight: "500",
            }}
          >
            <strong>Error:</strong> {error}
          </div>
        )}

        <div
          style={{
            padding: "28px",
            borderRadius: "10px",
            background: "#111827",
            color: "#fff",
            marginBottom: "25px",
            boxShadow: "0 8px 24px rgba(0, 0, 0, 0.15)",
          }}
        >
          {loading ? (
            <div style={{ textAlign: "center" }}>
              <div className="spinner"></div>
              <p style={{ marginTop: "16px" }}>Connecting to WebSocket...</p>
            </div>
          ) : (
            <>
              <div
                style={{
                  display: "flex",
                  justifyContent: "space-between",
                  gap: "16px",
                  flexWrap: "wrap",
                  alignItems: "center",
                }}
              >
                <div>
                  <p style={{ color: "#9ca3af", marginBottom: "8px" }}>
                    Connection
                  </p>
                  <h3 style={{ margin: 0 }}>
                    {connected ? "Connected" : "Disconnected"}
                  </h3>
                </div>

                <div>
                  <p style={{ color: "#9ca3af", marginBottom: "8px" }}>
                    Latest Status
                  </p>
                  <span
                    style={{
                      display: "inline-block",
                      padding: "8px 14px",
                      borderRadius: "999px",
                      fontWeight: 700,
                      background:
                        latestStatus.label === "SUSPICIOUS"
                          ? "#dc2626"
                          : "#16a34a",
                    }}
                  >
                    {latestStatus.label}
                  </span>
                </div>

                <div>
                  <p style={{ color: "#9ca3af", marginBottom: "8px" }}>
                    Latest Score
                  </p>
                  <h3 style={{ margin: 0 }}>{latestScore}</h3>
                </div>
              </div>
            </>
          )}
        </div>

        <div
          style={{
            marginTop: "25px",
            padding: "20px",
            background: "#f8f9ff",
            borderRadius: "8px",
            border: "1px solid #e0e0e0",
          }}
        >
          <h3 style={{ color: "#667eea", marginBottom: "15px" }}>
            Live Predictions
          </h3>

          {predictions.length === 0 ? (
            <p style={{ color: "#666" }}>
              No predictions received yet. Detection may still be processing.
            </p>
          ) : (
            predictions.map((item, index) => (
              <div
                key={`${item.token}-${index}`}
                style={{
                  padding: "12px",
                  borderBottom:
                    index === predictions.length - 1
                      ? "none"
                      : "1px solid #ddd",
                  display: "flex",
                  justifyContent: "space-between",
                  gap: "12px",
                }}
              >
                <strong
                  style={{
                    color: item.label === "SUSPICIOUS" ? "#dc2626" : "#16a34a",
                  }}
                >
                  {item.label}
                </strong>

                <span>Score: {Number(item.score).toFixed(2)}</span>
              </div>
            ))
          )}
        </div>

        <div style={{ marginTop: "30px", display: "flex", gap: "12px" }}>
          <a
            href="/analyze"
            className="btn"
            style={{
              padding: "14px 28px",
              fontSize: "1.05rem",
              fontWeight: "600",
              flex: 1,
              textAlign: "center",
              textDecoration: "none",
              display: "inline-block",
            }}
          >
            Back to Analysis
          </a>
        </div>
      </div>
    </div>
  );
}
