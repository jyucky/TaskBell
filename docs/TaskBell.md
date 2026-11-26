# 実装
- [[Java]]
- JSONの読み込み処理にsplitを使うと記述が複雑になるので書き込み、読み込み共に[[Jacksonライブラリ]]を使用する。

### 詳細
- Tableview
	- 1行分のデータオブジェクトを作り、それをテーブルのリストに追加する仕組み
	- `TableView<TaskItem>`は、このテーブルの行が何のオブジェクトかを示す。
	- `TableColumn<TaskItem, LocalDate>`
		- 1つ目のTaskItemは行の型
		- 2つ目は列のセルに表示する値の型

- TaskItemクラス
	- 1行分のデータをまとめて持つ

- `public TaskItem(...)`
	- コンストラクタ
	- `new  Taskitem()`でオブジェクトを作るときに最初に呼ばれる
	- This.〇〇はクラスのフィールド、右側は引数

- `public static class TaskItem{}`
	- staticが必要な理由
		- なしだとMainControllerに紐づいてしまう。単独で `new TaskItem()` を呼べなくなる
		- staticを付けると単独で`new TaskItem()`を呼ぶことが出来る

- getter
	- `public LocalDate getDeadline()`, `public int getPriority()`, `public String getCourse()`, `public String getContent()`が該当する
	- フィールドがprivateのため、外部から保存された値を読みために必要

- setter
	- `public void setDeadline(LocalDate deadline) {}`,`public void setPriority(int priority) {}`,`public void setCourse(String course) {}`,`public void setContent(String content) {}`が該当
	- JacksonがJSONを読み込むのに必要。
	- 空のコンストラクタ(`new TaskItem()`)を呼んで、空のインスタンスを作成する。そのため`public TaskItem()`が必要になる。
	- JSONから読み取った値を、setterを使い、代入していく。これにより起動時に表が作成される。

- setCellValueFactory
	- この列のセルにどの行の値を表示するのかを決める
	- `PropertyValueFactory("deadline")`名前の文字列から値を取り出してくれる

- new TaskItem(引数)
	- コンストラクタに取得した文字を渡す
	- `public TaskItem()`がフィールドに代入

- `List<TaskItem> taskItems`
	- List型の変数
	- TaskItemのものを複数件入れることが出来る。
	- `taskItems`変数名。このリストに付けた名前

- `save(tableView.getItems());`
	- tableViewの全データを丸ごとsaveメソッドへ渡す。

