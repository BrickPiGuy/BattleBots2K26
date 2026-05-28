# BattleBots2K26

Android app prototype for creating robot fighters, storing them in a local SQLite database, and running quick head-to-head battles.

## Overview

BattleBots2K26 is a simple single-screen Android app where you can:

- Add bots with name, type, power, and health
- Persist bots locally using SQLite
- View all saved bots with win/loss stats
- Run a battle between the first two bots in the list

This project is currently focused on core CRUD-style data flow and game logic basics.

## Current Features

- Bot model with the following fields:
  - id
  - name
  - type
  - power
  - health
  - wins
  - losses
- SQLite database helper for:
  - creating the bots table
  - inserting bots
  - reading all bots
  - updating battle records
  - deleting bots
- Main activity UI for:
  - entering bot details
  - adding a bot
  - showing all bots
  - triggering a battle

## Battle Logic (Current)

- A battle uses only the power field to decide the winner
- If bot1 power is greater than bot2 power, bot1 gets a win and bot2 gets a loss
- Otherwise, bot2 gets a win and bot1 gets a loss
- Health is currently stored and displayed but not used in battle calculations yet

## Tech Stack

- Language: Java
- Platform: Android
- Database: SQLite (SQLiteOpenHelper)
- Build system: Gradle (Kotlin DSL)
- Min SDK: 26
- Target SDK: 36

## Project Structure

```text
app/
  src/main/java/com/example/battlebots/
    Bot.java
    BotDatabaseHelper.java
    MainActivity.java
  src/main/res/layout/
    activity_main.xml
```

## Getting Started

### Prerequisites

- Android Studio (latest stable recommended)
- Android SDK installed for API level 36
- JDK 11

### Run the app

1. Clone the repository.
2. Open the project in Android Studio.
3. Let Gradle sync complete.
4. Run on an emulator or a physical Android device.

### Build from terminal

```bash
./gradlew assembleDebug
```

## How To Use

1. Enter Name, Bot Type, Bot Power, and Bot Health.
2. Tap Add to save the bot.
3. Tap Show to display all bots and records.
4. Tap Battle to run a match between the first two stored bots.

## Notes

- Bot data is stored locally on-device in battle_bots.db.
- Battle currently compares only two bots at a time (first two returned from the database).
- Input validation and richer battle rules can be improved in future updates.

## Future Improvements

- Add input validation and friendly error messages
- Improve battle logic to include health and type advantages
- Add bot list management UI (delete/edit/select fighters)
- Add sorting and leaderboard views
- Add unit and instrumentation tests for battle and database behavior

## License

No license file is currently included in this repository.
If you plan to share or distribute this project, add a LICENSE file.
