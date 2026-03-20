##  Update Summary / 変更概要
- ユーザーのアレルギー成分や予算に基づいた製品のフィルタリングロジックを `UserService` に実装しました。
- Implemented filtering logic in `UserService` to match products based on user allergies and budget constraints.

##  Details / 詳細
- **Allergy Filtering**: 製品の成分リスト（JSON形式由来の `List<String>`）の中に、ユーザーが登録したアレルギー物質が含まれていないかをチェックする機能を実装しました。
- **Budget Check**: 製品の価格と想定使用期間から月額コストを算出し、ユーザーの月間予算内に収まるかを判定するロジックを追加しました。
- **Japanese Comments**: 処理の内容について日本語でJavadocおよびコメントを記載しました。

- **Allergy Filtering**: Implemented a check to ensure no user-registered allergens are present in the product's ingredient list (derived from JSON data).
- **Budget Check**: Added logic to calculate monthly costs based on price and replacement interval, ensuring they stay within the user's monthly budget.
- **Japanese Comments**: Provided Javadoc and internal comments in Japanese for better clarity.

---

## 外部パッケージに依頼したい定義 / External Requirements
このサービスを利用するために、以下のデータの受け渡しを想定しています。

### Controller / DTO
`Map<String, Object>` での実装としていますが、実際には以下のフィールドを持つ DTO または Entity からの変換が必要です。
- ユーザー側: `allergies` (カンマ区切り文字列), `monthlyBudget` (数値)
- 製品側: `ingredients` (Stringのリスト), `price` (数値), `replacementIntervalMonths` (数値)
