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
- [[Jacksonライブラリ]]

- `Files.writeString()`
	- 文字列を指定されたファイルに書き出す
	- (パス, 内容)のように書く

- `Files.readString()`
	- 指定されたファイルの内容をStringとして読む。

- `Files.exists()`
	- ファイルの存在を確認
