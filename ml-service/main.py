from fastapi import FastAPI
from pydantic import BaseModel

app = FastAPI()

class Item(BaseModel):
    name: str
    value: int

@app.get("/")
def read_root():
    return {"message": "Python ML Service is running!"}

@app.post("/predict")
def predict(item: Item):
    # ここに機械学習ロジックを書く
    result = item.value * 2
    return {
        "input_name": item.name,
        "prediction": result,
        "status": "success"
    }