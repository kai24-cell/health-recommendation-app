import vertexai
from vertexai.generative_models import GenerativeModel

def get_recommend_reason(item_name):
    # APIキーは必要ない
    vertexai.init(project="gdgochackason", location="asia-northeast1")

    model = GenerativeModel("gemini-1.5-flash")

    # プロンプト
    prompt = f"ユーザーに「{item_name}」をレコメンドします。おすすめする理由を100文字程度で出力してください。"

    # AIの返答を取得
    response = model.generate_content(prompt)
    return response.text