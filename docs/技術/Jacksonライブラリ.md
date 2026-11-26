- JSONの読み書きを行う
	- 特に読み込み処理を簡単に扱える
	- 導入するにはpom.xmlの`<dependencies>`に以下を追加
```
	<!-- https://mvnrepository.com/artifact/com.fasterxml.jackson.core/jackson-databind -->
    <dependency>
        <groupId>com.fasterxml.jackson.core</groupId>
        <artifactId>jackson-databind</artifactId>
        <version>2.23.0</version>
    </dependency>
    <!-- https://mvnrepository.com/artifact/com.fasterxml.jackson.core/jackson-annotations -->
    <dependency>
        <groupId>com.fasterxml.jackson.core</groupId>
        <artifactId>jackson-annotations</artifactId>
        <version>2.23</version>
    </dependency>
    <dependency>
      <groupId>com.fasterxml.jackson.datatype</groupId>
      <artifactId>jackson-datatype-jsr310</artifactId>
      <version>2.23.0</version>
	</dependency>
```
  
  - 標準では日付型の扱いができないので、`jackson-datatype-jsr310`を追加する必要がある。
  - import文は以下
```
	import com.fasterxml.jackson.databind.ObjectMapper;
	import com.fasterxml.jackson.databind.json.JsonMapper;
```
## 書き込み処理
- ObjectMapperにJavaTimeModuleを登録する。`findAndAddModules()`を使うことで、自動検出して登録できる。
- `build()`指定した設定を確定させ、実際に使えるJsonMapperのインスタンスを生成する。
- `mapper.writeValueAsString()`でStringに変換

## 読み込み処理
- `mapper.readValue()`
	- JacksonにJSON文字列をJavaオブジェクトに変換を命令する
	- 第1引数 JSON文字列
	- 第2引数 何に変換するかを指定
- `new TypeReference<List<TaskItem>>() {}`
	- `new TypeReference` 複雑な型情報を入れておくための専用クラス
	- `<List<TaskItem>>` TypeReferenceの<>の中にTaskItemのListと書き込む
	- `{}`は匿名クラスとしてインスタンス化