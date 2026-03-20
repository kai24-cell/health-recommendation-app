##  Update Summary / 変更概要
- フロントエンドから送られてくる肌質（SkinType）の定義と、レコメンドリクエストを受け取るためのデータ構造（DTO）を `service` パッケージ内に追加しました。
- Added skin type definitions (SkinType) and a data structure (DTO) for receiving recommendation requests from the frontend within the `service` package.

##  Details / 詳細
- **SkinType Enum**: フロントエンドから送られる文字列（"Acne", "Dryness", "Oiliness", "Redness"）と、それに対応する日本語の説明を管理する列挙型を作成しました。
- **RecommendationRequest DTO**: 予算、アレルギー、悩み事など、レコメンドに必要な情報をまとめて受け渡すためのクラスを作成しました。
- **Scope Restriction**: `service` パッケージ内のみにファイルを作成し、他パッケージへの影響を抑えています。

- **SkinType Enum**: Created an enum to manage the strings sent from the frontend ("Acne", "Dryness", "Oiliness", "Redness") and their corresponding Japanese descriptions.
- **RecommendationRequest DTO**: Created a class to consolidate information needed for recommendations, such as budget, allergies, and concerns.
- **Scope Restriction**: Files were created strictly within the `service` package.

---

## 活用方法 / Usage
今後 `UserService` 内でこれらのクラスを使用することで、以下のような型安全な実装が可能になります：
```java
SkinType type = SkinType.fromString(request.getSkinType());
if (type == SkinType.ACNE) {
    // ニキビ・肌荒れ向けのフィルタリング
}
```
