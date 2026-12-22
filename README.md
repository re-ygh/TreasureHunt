# Treasure Hunt

A two-player, turn-based Java console game on a 10×10 grid, featuring treasure, portals, traps, breakable walls and player abilities.

**Stack:** Java · OOP · 2D arrays · File I/O

## Run locally

Requires a JDK and a terminal that supports ANSI colors.

```bash
javac *.java
java Main
```

From the menu, start a new game, load a previous game, or review the last game log. The program writes local save and log files in its working directory.

## Source

- [Main.java](Main.java) — game loop, persistence and menu.
- [Player.java](Player.java) and [Entity.java](Entity.java) — player and board entity models.
- [Gameboard.java](Gameboard.java) — board interface.
- Individual classes implement portals, bombs, walls and treasure.

**Scope:** educational application; no automated test suite is included.

[Engineering portfolio](https://rezayaghoubi.site/)
