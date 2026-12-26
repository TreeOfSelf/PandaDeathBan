<img width="128" height="128" alt="icon" src="https://github.com/user-attachments/assets/255f547a-7ee0-4616-bfbb-7889e825505f" />

# Panda Death Ban

Drop-in Fabric server mod that adds death bans to your server.   

### Features
- Doesn't ban instantly like most mods. Most mods instant-ban you which is jarring. This mod has a configurable timer where you stare at the death screen unable to respawn before it bans you.
- Configurable ban time
- Configurable ban message
- Optional shorter bans for a new player's first death, with their own messages: one for being killed by a player, one for everything else
- Supports ACTUAL hardcore worlds, shows hardcore hearts to your players, without allowing them to go into spectator. (Must be enabled in your level.dat or server.properties at world generation)

## Commands
`/deathbanreset {username}` to unban someone

## Configuring

`config/PandaDeathBan.json` generated at runtime.
```json
{
  "banDurationSeconds": 604800,
  "disconnectTimerSeconds": 5,
  "banMessage": [
    "<red>☠ You are Dead ☠</red>",
    "",
    "<white>You can join in: <yellow>%death_time_remaining%</yellow></white>",
    "",
    "<gray>Discord: discord.hardcoreanarchy.gay</gray>"
  ],
  "newPlayerPlaytimeSeconds": 0,
  "newPlayerPvpBanSeconds": 900,
  "newPlayerBanSeconds": 3600,
  "newPlayerPvpBanMessage": [
    "<red>☠ Looks like you got spawn killed ☠</red>",
    "",
    "<white>You can join in: <yellow>%death_time_remaining%</yellow></white>",
    "",
    "<white>Be careful who you trust, and don't share your coords.</white>",
    "<gray>First deaths get a short ban. The next one is %full_ban_time%.</gray>"
  ],
  "newPlayerNoBanMessage": [
    "<red><bold>You were killed by another player. Do not trust anyone, and don't share your coords!",
    "<yellow>You were not banned because it was your first death. The next death bans you for %full_ban_time%."
  ],
  "newPlayerBanMessage": [
    "<red>☠ You are Dead ☠</red>",
    "",
    "<white>You can join in: <yellow>%death_time_remaining%</yellow></white>",
    "",
    "<white>Be careful out there.</white>",
    "<gray>First deaths get a short ban. The next one is %full_ban_time%.</gray>"
  ]
}
```

`newPlayerPlaytimeSeconds`: a first death with less playtime than this gets the shorter ban. `0` turns it off, `3600` is one hour.

`newPlayerPvpBanSeconds`: set to `0` for no ban at all when a player killed them. They respawn right away and get `newPlayerNoBanMessage` in chat.

## Try it out
`hardcoreanarchy.gay`   (Deathban Anarchy)  

## Support
[Support discord here!]( https://discord.gg/3tP3Tqu983)

## License
[CC0](https://creativecommons.org/public-domain/cc0/)
