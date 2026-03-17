from fastapi import FastAPI
from gemini_api import get_recommend_reason # さっき作った関数を呼び出す
from pydantic import BaseModel

app = FastAPI()

# データの受け取り形式を定義
class Item(BaseModel):
    item_name: str
    skin_type: str  # 例: "乾燥肌", "脂性肌"
    moisture_level: int  # 例: 20 (水分量%)

@app.post("/recommend")
def recommend(item: Item):
    # ここを書き換え！
    # 受け取った肌質(item.skin_type)や水分量(item.moisture_level)も一緒にGeminiへ送る
    reason = get_recommend_reason(
        item.item_name, 
        item.skin_type, 
        item.moisture_level
    )
    
    return {
        "item_name": item.item_name,
        "skin_type": item.skin_type,         # 確認用にレスポンスに含める
        "moisture_level": item.moisture_level, # 確認用にレスポンスに含める
        "recommend_reason": reason
    }