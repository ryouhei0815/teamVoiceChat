# Team Voice Chat

[Simple Voice Chat](https://modrinth.com/plugin/simple-voice-chat) のアドオン MOD です。
スコアボードのチーム（`/team`）ごとに **ボイスチャット** と **テキストチャット** を分離します。
PvP やチーム対抗戦で、相手チームに声や会話が漏れないようにできます。

## 動作環境

| 項目 | バージョン |
|---|---|
| Minecraft | 1.20.1 |
| Forge | 47 以降 |
| Simple Voice Chat | 1.20.1-2.5.0 以降（必須） |

| 入れる場所 | 必要なもの |
|---|---|
| サーバー | この MOD + Simple Voice Chat |
| クライアント | Simple Voice Chat のみ（この MOD は不要） |

この MOD はサーバー側だけで動きます。

## 機能

### ボイスチャットのチーム分離

| 話す人 → 聞く人 | 聞こえるか |
|---|---|
| 同じチーム → 同じチーム | ○ |
| 違うチーム → チームの人 | ✕ |
| 誰でも → チーム未所属の人 | ○ |
| 誰でも → スペクテイター | ○ |
| チーム未所属の人 → チームの人 | ✕ |

近接ボイスだけでなく、グループ通話などすべての音声が対象です。
チーム未所属の人とスペクテイターは全員の声が聞こえるので、観戦や運営に使えます。

### テキストチャットのチーム化

チームに所属しているプレイヤーが普通にチャットすると、自動でチームチャット（`/teammsg`）として送られます。
チーム未所属のプレイヤーは通常の全体チャットのままです。

### 全体チャット `/all`

```
/all <メッセージ>
```

チームに関係なく、サーバーにいる全員にメッセージを送ります。

## 設定

ゲームルール `teamVoiceChat` でオン・オフを切り替えられます（初期値: `true`）。

```
/gamerule teamVoiceChat false
```

`false` にすると、ボイスもチャットも通常どおり全員に届きます。

## 使い方の例

```
/team add red
/team add blue
/team join red Alice
/team join blue Bob
```

Alice と Bob はお互いの声もチャットも届かなくなります。

## ビルド

```
./gradlew build
```

`build/libs/teamvoice-<version>.jar` が生成されます。

## ライセンス

[0BSD](LICENSE)
