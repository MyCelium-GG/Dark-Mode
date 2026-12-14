![Dark Mode](docs/img/page/title.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/dark-mode"><img src="https://img.shields.io/curseforge/dt/1778707?style=flat-square&logo=curseforge&logoColor=white&label=downloads&color=F16436" alt="CurseForge downloads"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/dark-mode/files"><img src="https://img.shields.io/badge/Minecraft-26.1%20--%2026.4-62B47A?style=flat-square" alt="Minecraft 26.1 to 26.4"></a>
  <img src="https://img.shields.io/badge/loaders-Fabric%2C%20Forge%2C%20NeoForge-1E88E5?style=flat-square" alt="Fabric, Forge, NeoForge">
  <img src="https://img.shields.io/badge/side-client%20only-8E44AD?style=flat-square" alt="Client only">
  <img src="https://img.shields.io/badge/Java-25-E76F00?style=flat-square&logo=openjdk&logoColor=white" alt="Java 25">
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="https://img.shields.io/badge/requires-Mycel-F16436?style=flat-square&logo=curseforge&logoColor=white" alt="Requires Mycel"></a>
  <a href="https://wiki.mycelium-gg.org/darkmode/"><img src="https://img.shields.io/badge/docs-wiki-0A7BBB?style=flat-square" alt="Docs on the wiki"></a>
  <a href="https://github.com/MyCelium-GG/Dark-Mode/blob/main/LICENSE"><img src="https://img.shields.io/github/license/MyCelium-GG/Dark-Mode?style=flat-square&color=F2C14E" alt="License"></a>
</p>

<p align="center">
  <a href="https://wiki.mycelium-gg.org/darkmode/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![A chest screen in dark mode](docs/img/page/chest.png)

![What it does](docs/img/page/h-what-it-does.png)

You're playing at night, you open a chest and a bright grey screen hits you in the face. Dark Mode turns every screen dark: menus, inventories, furnaces, anvils, books, the creative menu and even the red Mojang loading screen.

Resource packs usually cover only Minecraft itself. This mod also darkens the screens of your other mods, without any extra setup. Items, hearts and logos keep their colors, and dark text gets brighter so you can still read it.

![Make it yours](docs/img/page/h-make-it-yours.png)

Open **Options** and click **Dark Mode**. Choose between the themes Neutral, Midnight, Forest, Plum, Ember and Winter, and set how dark it should be, from soft grey to almost black. You can darken the hotbar too.

If a screen from another mod looks wrong, add that mod to **Mods to leave alone** and it stays as it was.

![An inventory in the Midnight theme](docs/img/page/midnight.png)

![Your own loading screen](docs/img/page/h-your-own-loading-screen.png)

The loading screen can be black, dark grey, midnight blue or plum, or show one of the Christmas scenes with falling snow. You can also drag any PNG picture onto the settings screen, and it becomes your loading screen.

![The Christmas Village loading screen, a snowy village with lit windows](docs/img/page/christmas-village.png)

![How to install](docs/img/page/h-how-to-install.png)

Put Dark Mode and Mycel, the small library all our mods use, into your mods folder. On Fabric you also need Fabric API. It runs only in your own game, so it works on every server.

- **Minecraft**: 26.1 to 26.4
- **Loaders**: Fabric, Forge and NeoForge
- **Java**: 25
- **Languages**: English, German, Spanish, French, Dutch, Brazilian Portuguese, Russian, Polish, Italian, Japanese, Simplified Chinese

![Settings](docs/img/page/h-settings.png)

The settings are in `config/darkmode.json`. You can also change them in game: from the mod list, on Fabric with Mod Menu, or with `/mycel set darkmode`.

| Key | Default | What it does |
| --- | --- | --- |
| `enabled` | `true` | Turns dark screens on or off. |
| `theme` | `NEUTRAL` | The tint: `NEUTRAL`, `MIDNIGHT`, `FOREST`, `PLUM`, `EMBER` or `WINTER` (with snow behind menus). |
| `brightness` | `30` | How bright dark screens are, from 8 to 60 percent of normal. |
| `loadingScreen` | `BLACK` | What the Mojang screen shows: `BLACK`, `CHARCOAL`, `MIDNIGHT`, `PLUM`, `RED` (normal), `CHRISTMAS_VILLAGE`, `CHRISTMAS_GIFTS`, `CHRISTMAS` (the legacy pixel-art scene) or `CUSTOM` (your image from `config/darkmode/loading.png`). |
| `modScreens` | `true` | Also darken screens from other mods. |
| `hud` | `false` | Also darken the hotbar and other parts of the HUD. |
| `drawnBackgrounds` | `true` | Darken light backgrounds that screens draw in code. |
| `readableText` | `true` | Brighten dark text so it stays readable. |
| `skippedMods` | `[]` | Mod ids whose screens stay as they are, such as `create`. |

![Anonymous stats](docs/img/page/h-anonymous-stats.png)

Dark Mode can send anonymous stats and errors in its own code. In your own game a screen asks you first, and nothing is sent before you agree. [What is sent](https://wiki.mycelium-gg.org/privacy#mod-stats)

Every detail is on the wiki.

<p align="center">
  <a href="https://wiki.mycelium-gg.org/darkmode/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![More from MyCelium](docs/img/page/h-more-from-mycelium.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/better-server-list"><img src="docs/img/page/b-better-server-list.png" alt="Better Server List" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/bread-fps"><img src="docs/img/page/b-bread.png" alt="Bread" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/f3-keybinds"><img src="docs/img/page/b-f3-keybinds.png" alt="F3 Keybinds" height="45"></a>
</p>
