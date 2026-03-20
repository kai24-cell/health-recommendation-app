##  Update Summary / 変更概要
- ユーザーが過去に使用した製品の履歴と、その感想（GOOD/BAD）を管理するための `UserHistoryService` を実装しました。
- Implemented `UserHistoryService` to manage user product usage history and their feedback (GOOD/BAD).

##  Details / 詳細
- **History Registration**: ユーザーID、製品ID、および感情（GOOD/BAD）を紐付けて保存するロジックを実装しました。
- **History Retrieval**: 特定のユーザーに関連付けられた過去の使用履歴を一覧取得する機能を追加しました。
- **Matching Foundation**: 過去に「BAD」と評価された製品に含まれる成分を、将来的に推奨エンジンで除外するための判定ロジックの雛形を作成しました。
- **Japanese Comments**: 処理の意図を明文化するため、日本語のコメントを付与しました。

- **History Registration**: Implemented logic to link and save user IDs, product IDs, and sentiments (GOOD/BAD).
- **History Retrieval**: Added functionality to retrieve a list of past usage history for a specific user.
- **Matching Foundation**: Created a skeleton for detecting ingredients from "BAD" rated products to be excluded by the recommendation engine in the future.
- **Japanese Comments**: Added Japanese comments to explain the implementation intent.

---

## 外部パッケージに依頼したい定義 / External Requirements
このサービスを永続化層と正しく接続するために、以下の定義が必要となります。

### Entity (com.example.demo.entity)
- `UserHistoryEntity`: `userId`, `productId`, `sentiment` (String), `usedAt` (Timestamp) を持つエンティティの定義。

### Repository (com.example.demo.repository)
- `UserHistoryRepository`: 上記エンティティをDBに保存・検索するためのリポジトリ（`JpaRepository`）の作成。
- `findByUserId(Long userId)` メソッドの実装。
