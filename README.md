# Memory Puzzle
An Android memory game: watch the circles light up, then tap them back in the same order.

<p align="center"><img src="docs/demo.gif" alt="Playing three levels on Medium" width="300"></p>

## Screenshots
<table>
  <tr>
    <td align="center"><img src="docs/menu.png" alt="Main menu" width="220"><br>Menu</td>
    <td align="center"><img src="docs/gameplay.png" alt="A circle flashing during a level" width="220"><br>Watching the pattern</td>
    <td align="center"><img src="docs/level-complete.png" alt="Hard mode, level completed" width="220"><br>Hard mode</td>
  </tr>
</table>

## Features
- Three difficulties: Easy (4 circles), Medium (6) and Hard (10)
- Circles get random sizes and spots without overlapping, drawn on a custom `View`
- Each level adds one more step to the pattern and replays the whole thing with a flash animation
- Tap the circles in the same order to clear the level
- A wrong tap ends the game, with Retry and Main Menu buttons

## Built with
- Java
- Android SDK (custom `View` drawn on a `Canvas`, `ValueAnimator` for the flashes)
- AndroidX AppCompat and ConstraintLayout
- Material Components

## Running it
Open the top-level folder in Android Studio and run the `app` module on an emulator or phone running Android 7.0 (API 24) or newer. It targets API 34.
