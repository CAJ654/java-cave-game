# Java Cave Game

A text adventure played in the terminal. You wake up in a cold, dim room with no memory, and have to explore your way out. The game is still a work in progress.

## Requirements

- Windows
- A Java Development Kit (JDK). `run.bat` looks in `JAVA_HOME`, then your `PATH`, then the copy bundled with Android Studio.

## How to compile

`run.bat` compiles the game for you. To compile it yourself, run this from the project folder:

```
javac -d out -sourcepath ".;stubs" Dungeon.java Level1.java Player.java Story.java
```

The compiled files go in `out/`. To start the compiled game:

```
java -cp out Dungeon
```

These two commands need `javac` and `java` on your `PATH`. If they aren't, use `run.bat` instead.

## How to run

In a terminal, from the project folder:

```
.\run.bat
```

This compiles the game into `out/` and starts it.

## How to play

The map prints after each turn. `x` is you. Type a command and press Enter. `Interact?` means something next to you may be usable.

| Command | Short | Action |
|---|---|---|
| `up`, `down`, `left`, `right` | `u`, `d`, `l`, `r` | Move one space |
| `collect key` | `ck` | Pick up a key (`~`) |
| `open door` | `od` | Open a door (`D`) |
| `open locked door` | | Unlock a locked door (`@`) using a key |
| `investigate table` | `it` | Search a table (`[]`) |
| `investigate bookshelf` | `ib` | Search a bookshelf (`B`) |
| `investigate fireplace` | `if` | Examine the fireplace (`[%`) |
| `take inventory` | | Show your location and items |

Stand directly above, below or beside an object to use it. Answer `yes` or `y` to collect or place an item.

There is no quit command. Press `Ctrl+C` to stop the game.

## Project layout

| Path | Contents |
|---|---|
| `Dungeon.java` | Movement, setting sail and the main game loop |
| `Level1.java` | Level 1 map, map views and object interactions |
| `Player.java` | Player position and inventory |
| `Story.java` | Story text (not yet shown in the game) |
| `stubs/` | Local stand-ins for Code.org's `org.code.theater` and `org.code.media` libraries |
| `run.bat` | Build and run script |

## Known limitations

- The game was written for Code.org's Java Lab. The local stand-ins let it compile, but images are not displayed.
