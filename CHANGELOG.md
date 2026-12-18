# Changelog

## [1.5.2] - 2026-12-18

### Changed
- NeoForge and Forge: also for Minecraft 26.4.1.
- Requires Mycel 1.9.2 or newer.

### Fixed
- Forge 26.4: no more crash at startup on Forge 26.4-67.0.6 and newer, which includes Forge for 26.4.1 (Forge removed the call the mod used to add its settings screen).

## [1.5.1] - 2026-12-17

### Changed
- Fabric: also for Minecraft 26.4.1 (the 26.4 jar runs on it unchanged).
- Requires Mycel 1.9.1 or newer.

## [1.5.0] - 2026-12-17

### Added
- Fabric: the settings button in Mod Menu opens the Dark Mode screen with its themes and previews, the same screen as the Options button and the Mods list on Forge and NeoForge. Before, Mod Menu showed a plain list of the settings.

### Changed
- Requires Mycel 1.9.0 or newer.

## [1.4.2] - 2026-12-11

### Added
- Forge support on Minecraft 26.4.

### Changed
- Requires Mycel 1.8.2 or newer.

## [1.4.1] - 2026-12-09

### Added
- NeoForge support on Minecraft 26.4.

### Changed
- Requires Mycel 1.8.1 or newer.

## [1.4.0] - 2026-12-08

### Added
- Minecraft 26.4 support on Fabric. Forge and NeoForge follow as soon as they support 26.4.

### Changed
- Requires Mycel 1.8.0 or newer.

## [1.3.0] - 2026-11-27

The new Christmas loading screens.

### Added
- Christmas Village loading screen: a snowy village with a candy cane lamp and tall Christmas trees, shot in Minecraft with shaders, with light snow falling over it.
- Christmas Gifts loading screen: a big tree with presents under it at sunset, shot in Minecraft with shaders, with light snow falling over it.

### Changed
- The Dark Mode button is now a normal button in the Options menu, under Credits & Attribution, instead of sitting in the top left corner.
- The first Christmas loading screen is now called Christmas (legacy). If you picked it, you keep it.

## [1.2.0] - 2026-11-19

### Added
- Dutch, Polish, Italian and Japanese, so it is now in 11 languages. The "Mycel is missing" message is translated too.

### Changed
- Needs Mycel 1.7.0.

## [1.1.0] - 2026-11-11

The winter update.

### Added
- Christmas loading screen: a snowy clearing at sunset behind the Mojang logo, with a lit Christmas tree and presents, a log cabin with a smoking chimney, snowmen, lanterns, a frozen pond and snowy mountains. Built in Minecraft, turned into pixel art, with light snow falling over it.
- Your own loading screen: drag a PNG onto the Dark Mode settings screen (or put it in `config/darkmode/loading.png`) and pick "Your image". It fills the window like a wallpaper.
- Winter theme: icy blue dark screens with snow gently falling behind every menu.

### Changed
- Installed without Mycel, the game no longer refuses to start. Dark Mode stays off and tells you in chat that Mycel is missing, with a download link. An outdated Mycel is still reported by the loader.

## [1.0.2] - 2026-11-04

### Changed
- Built for Mycel 1.6.1: chat messages get the new MyCelium look, and Mycel can share anonymous stats if you agree. What is sent: https://wiki.mycelium-gg.org/privacy#mycel-stats

## [1.0.1] - 2026-11-03

### Changed
- Built for Mycel 1.5.2, NeoForge 26.3.0.101 (the first stable NeoForge for 26.3), NeoForge 26.1.2.126, Forge 66.1.2 and Fabric API 0.165.0.
- A screen texture Dark Mode cannot recolor now stays as it was instead of stopping the game, and is noted once in the log.

### Added
- Optional anonymous stats and error reports through FastStats (Minecraft 26.2 and 26.3). Nothing is sent until you agree on the screen shown at first start; change it any time in `config/faststats/config.properties`. What is sent: https://wiki.mycelium-gg.org/privacy#mod-stats

## [1.0.0] - 2026-11-01

### Added
- Dark menus, inventories and other screens, including screens from other mods.
- A dark Mojang loading screen in black, charcoal, midnight or plum.
- Five themes and a brightness slider.
- Options to include the HUD, leave out mod screens, skip specific mods, darken drawn backgrounds and brighten dark text.
- A settings screen, opened with a button in the Options menu.
- German, Spanish, French, Brazilian Portuguese, Russian and Simplified Chinese.
