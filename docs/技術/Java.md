## 環境構築
- OpenJDK 25のインストール
- ビルドツール(Maven)
	- 環境変数にパスを通す
- Mavenユーティリティ [mvn-arch](https://github.com/sosuisen/mvn-arch/releases)
- VSCode
	- 拡張機能
		- Extension Pack For Java (Microsoft)
		- JavaFX Essentials Pack (sosuisha)
- Scene Builder

## 実装
- Tableview
	- 1行分のデータオブジェクトを作り、それをテーブルのリストに追加する仕組み
	- `TableView<TaskItem>`は、このテーブルの行が何のオブジェクトかを示す。
	- `TableColumn<TaskItem, LocalDate>`
		- 1つ目のTaskItemは行の型
		- 2つ目は列のセルに表示する値の型

- TaskItemクラス
	- 1行分のデータをまとめて持つ

- `public TaskItem()`
	- コンストラクタ
	- `new  Taskitem()`でオブジェクトを作るときに最初に呼ばれる
	- This.〇〇はクラスのフィールド、右側は引数

- getter
	- `public LocalDate getDeadline()`, `public int getPriority()`, `public String getCourse()`, `public String getContent()`が該当する
	- フィールドがprivateのため、外部から保存された値を読みために必要

- setCellValueFactory
	- この列のセルにどの行の値を表示するのかを決める
	- `PropertyValueFactory("deadline")`名前の文字列から値を取り出してくれる

- new TaskItem(引数)
	- コンストラクタに取得した文字を渡す
	- `public TaskItem()`がフィールドに代入