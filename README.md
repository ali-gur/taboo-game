# Taboo Game

A simple Android application for the popular word-guessing game, Taboo. The game is built using Java and Android SDK.

## About

Taboo is a word guessing party game where players take turns describing a word or phrase on a drawn card to their partner without using five common additional words or phrases also listed on the card.

## Features

*   Simple and intuitive user interface
*   Large database of words and phrases
*   Built-in timer to keep track of game rounds
*   Ability to skip difficult words
*   Scoreboard to track team performance
*   Smooth animations and transitions

## Technology

This Android app is built with:
*   **Java 11** for the core logic and game mechanics
*   **Android SDK 34** with minimum SDK 24 support
*   **JSON data storage** for game cards with Turkish word database
*   **Material Design components** for modern UI
*   **ConstraintLayout** for responsive layouts
*   **CountDownTimer** for game timing functionality
*   **Vibration feedback** for taboo word violations
*   **Singleton pattern** for game state management
*   **Activity-based navigation** with proper lifecycle management

## Architecture

The app follows a simple but effective architecture:

*   **GameState**: Central data model managing scores, turns, and game configuration
*   **GameStateHolder**: Singleton pattern for global state management
*   **Card/CardLoader**: JSON-based card system with category filtering
*   **Activity Flow**: MainActivity → ConfigActivity → GameActivity → NextTurnActivity → ResultActivity
*   **Data Persistence**: JSON assets with 40,000+ Turkish words across multiple categories
*   **UI Components**: Custom drawable backgrounds, rounded buttons, and smooth transitions

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
