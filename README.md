# Mekanism x Create
[![GitHub License](https://img.shields.io/github/license/BlueSheep2804/mekreate?style=for-the-badge)](https://github.com/BlueSheep2804/ToggleVisualize/blob/main/LICENSE)
![Latest version](https://img.shields.io/badge/dynamic/regex?url=https%3A%2F%2Fraw.githubusercontent.com%2FBlueSheep2804%2Fmekreate%2Frefs%2Fheads%2Fmain%2Fbuild.gradle.kts&search=const%20val%20mod_version%20%3D%20%22(.*)%22&replace=%241&style=for-the-badge&label=Latest%20version)

A mod that adds interoperability between Mekanism and Create.

## Features

### Create Recipe Processing with Mekanism

Adds Mekanism machines that can process Create recipes.  
These machines support upgrades, input/output side configuration, and Factory variants.

✅: Implemented / 🚧: Planned / 💤: Planned (Low Priority)

| Recipe              | Status |
|:--------------------|:------:|
| Rolling             |   ✅    |
| Milling             |   ✅    |
| Crushing            |   ✅    |
| Deploying           |   🚧   |
| Fan Processing      |   🚧   |
| Mixing              |   🚧   |
| Pressing            |   🚧   |
| Filling             |   🚧   |
| Draining            |   🚧   |
| Mechanical Crafting |   💤   |
| Sequenced Assembly  |   💤   |

### Gas Processing with Create
- **Mechanical Infuser**
  - Uses rotational power to infuse gas into items.
- **Gas Extractor**
  - Uses rotational power to extract gas from items.

The Mechanical Infuser can also be integrated into Sequenced Assembly.

### Heat Integration
Blaze Burners now release heat that can be used by Mekanism.

Additionally, a **Magma Cube Heater** is introduced, allowing you to generate heat using Mekanism's heat system as an alternative to Blaze Burners.

### Miscellaneous
- Zinc duplication recipes
- An Assembly Line variant of the Osmium Compression recipe
- Various materials

## Dependencies
- Required
  - Mekanism
  - Mekanism Addon Library
  - Create
  - Kotlin for Forge
- Optional
  - Evolved Mekanism (for compatibility with additional tiers of Factories)

---
JP

MekanismとCreateを相互連携するModです。

## 特徴
### Mekanism式のCreateレシピ加工
Createのレシピを処理するMekanismの機械を追加します。  
アップグレードや搬入出面設定なども行えますし、ファクトリー化にも対応しています。

✅: 実装済 / 🚧: 実装予定 / 💤: 実装予定(優先度低)

| レシピ       | 対応状況 |
|:----------|:----:|
| 圧延        |  ✅   |
| 製粉        |  ✅   |
| 破砕        |  ✅   |
| デプロイヤー    |  🚧  |
| ファン       |  🚧  |
| ミキサー      |  🚧  |
| 圧縮        |  🚧  |
| 液体注入      |  🚧  |
| 液体抽出      |  🚧  |
| メカニカルクラフト |  💤  |
| 組立ライン     |  💤  |

### Create式のガス加工
- **メカニカルインフューザー**
  - 回転力を使ってアイテムにガスを吹き込みます。
- **ガス抽出機**
  - 回転力を使ってアイテムからガスを抽出します。

また、メカニカルインフューザーを組立ラインに組み込むこともできます。

### 熱の相互利用
ブレイズバーナーからMekanismの熱を放出するようになりました。
また、Mekanismの熱を利用してブレイズバーナーの代わりに発熱する**マグマキューブヒーター**を追加します。

### その他
- 亜鉛の倍化レシピ
- 組立ライン版のオスミウム圧縮レシピ
- 様々な素材

## 依存関係
- 必須
  - Mekanism
  - Mekanism Addon Library
  - Create
  - Kotlin for Forge
- オプション
  - Evolved Mekanism(追加ティアのファクトリーに対応)
