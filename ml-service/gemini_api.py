import os
from google import genai
from dotenv import load_dotenv
from pathlib import Path

# .envの読み込みを確実にする
env_path = Path(__file__).parent / ".env"
load_dotenv(dotenv_path=env_path)

GEMINI_API_KEY = os.getenv("GEMINI_API_KEY")
client = genai.Client(api_key=GEMINI_API_KEY)

def get_recommend_reason(item_name, skin_type, moisture_level):
    # ロジックに基づいた科学的プロンプト
    prompt = f"""
    あなたは皮膚科学の専門家です。
    ユーザーの肌状態に基づき、商品「{item_name}」がなぜ最適なのか、成分の観点から科学的に説明してください。

    【ユーザー情報】
    - 肌タイプ: {skin_type}
    - 水分量スコア: {moisture_level}/100

    【回答の条件】
    - 130文字程度。
    - 配合成分が肌のバリア機能や保湿メカニズムにどう作用するか具体的に触れること。
    - 専門用語（NMF、閉塞作用、界面活性剤など）を適切に使用し、科学的な納得感を提供すること。
    """
    
    # モデル名を 2.5-flash に修正！
    response = client.models.generate_content(
        model='gemini-2.5-flash', 
        contents=prompt
    )
    return response.text