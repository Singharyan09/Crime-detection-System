from fastapi import FastAPI, UploadFile, File
from tensorflow import keras
import numpy as np
import cv2
import os

app = FastAPI()

MODEL_PATH = os.path.join("Models", "CustomCNN.h5")
model = keras.models.load_model(MODEL_PATH)

FRAME_SIZE = (150, 150)
THRESHOLD = 0.76


@app.get("/")
def home():
    return {"status": "ML service is running"}


@app.post("/predict")
async def predict(file: UploadFile = File(...)):
    contents = await file.read()

    np_arr = np.frombuffer(contents, np.uint8)
    image = cv2.imdecode(np_arr, cv2.IMREAD_COLOR)

    if image is None:
        return {
            "status": "error",
            "message": "Invalid image file"
        }

    image = cv2.resize(image, FRAME_SIZE)
    image = image / 255.0

    prediction = model.predict(np.array([image]))
    score = float(prediction[0][0])

    label = "SUSPICIOUS" if score > THRESHOLD else "NORMAL"

    return {
        "status": "ok",
        "label": label,
        "score": score
    }