from fastapi import FastAPI
from gemini_api import get_recommend_reason  

app = FastAPI()

@app.get("/api/recommend")
def recommend_endpoint(item_name: str):
    reason_text = get_recommend_reason(item_name)
    
    return {"item": item_name, "reason": reason_text}