# weather_forecast2

Yahoo!の気象情報APIから降水量を取得し、一覧で表示するAndroidアプリです。
Kotlinでの非同期通信とMVVMの基本的な形を、まず小さく一通り動かすために作りました。

## 機能

- 指定した地点（大阪市付近）の降水量を取得して表示
- 「実況（観測値）」と「予報」を区別して、日時ごとに一覧表示
- 読み込み中・取得成功・エラーの3つの状態に応じて表示を切り替え

## 使用技術

| 分類 | 内容 |
| --- | --- |
| 言語 | Kotlin |
| UI | XMLレイアウト + ViewBinding |
| 通信 | Retrofit / OkHttp（Gsonで変換） |
| 非同期処理 | Kotlin Coroutines / StateFlow |
| アーキテクチャ | MVVM（ViewModel + Repository） |
| API | Yahoo!オープンローカルプラットフォーム 気象情報API |

## 設計

役割ごとにパッケージを分け、画面から通信処理までの流れを一方向にしています。

```
MainActivity（表示）
   ↓ 呼び出し / ↑ 状態を受け取る
WeatherViewModel（画面の状態を管理）
   ↓
WeatherRepository（データ取得の窓口）
   ↓
WeatherApiService / RetrofitInstance（API通信）
```

### ポイント

- **画面の状態を sealed class で表現**
  `Loading` / `Success` / `Error` の3状態を `WeatherUiState` として定義しました。
  画面側は `when` で状態ごとの表示を書くだけになり、表示漏れがあればコンパイル時に気づけます。

- **StateFlow で状態を通知**
  ViewModel は状態を `StateFlow` で公開し、Activity はそれを購読して表示を更新します。
  書き換え可能な `MutableStateFlow` は ViewModel の中に閉じ込め、外からは読み取り専用にしています。

- **通信結果を Result で返す**
  Repository は例外をそのまま投げず `Result` で包んで返すため、ViewModel 側では成功と失敗を `fold` で分けて扱えます。

- **APIキーをソースコードに含めない**
  APIキーは `local.properties` に書き、ビルド時に `BuildConfig` へ埋め込む形にしています。キーがGitに上がらないようにするためです。

## 動かし方

1. Yahoo!デベロッパーネットワークでアプリケーションID（Client ID）を取得します。
2. プロジェクト直下の `local.properties` に次の1行を追加します。
   ```
   YAHOO_APP_ID=取得したID
   ```
3. Android Studio でプロジェクトを開いて実行します。

## 振り返り

作ってみると、このAPIで取れるのは「データが更新されたタイミングの前後」の降水量だけで、更新の間隔にもばらつきがありました。
天気アプリとして必要な情報量には足りないと判断し、次の [weather_forecast3](https://github.com/yasuki-sh/weather_forecast3) では気象庁の予報データに切り替えて、週間予報を表示するアプリを作りました。

また、日付の整形などの表示用の処理が Activity に残っているので、ここは ViewModel か専用のクラスに分けるのがよいと考えています。
