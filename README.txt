# ZOMBY BOMBY

Zomby Bomby is a single-player 2D shooting game where you fight off zombies and try to survive for 60 seconds.  
The player controls a character positioned at the right side of the play area,
moving up and down to shoot zombies that spawn randomly at random y-positions on the left side of the play area.

---

## Gameplay Overview

- The game lasts a maximum of 60 seconds.
- The player must survive until the timer ends.
- If any zombie reaches the right edge of the play area, the player loses.
- If the player survives for 60 seconds, they win.

### Zombie Types
| Type | Speed | Health | Description |
|------|--------|---------|--------------|
| Brute | Slow | 5 shots | Moves slowly but takes heavy damage. |
| Walker | Normal | 3 shots | Standard enemy. |
| Runner | Fast | 1 shot | Quick but weak. |

### Power-ups
Occasionally, brains appear as power-ups for zombies at random places in the play area.  
If a zombie collects one, it receives a buff, making gameplay more unpredictable.
The buff makes the zombie's speed fast and health 5.

---

## Technical Details

The game is written entirely in Java using VSCode.  
It runs on Windows, macOS, or Linux — any version of Java 8 or higher is supported.
The "assets" folder has all the relevant images, sounds and fonts.

---

## How to Run the Game

1. Extract the .zip file.
2. Open the entire project folder in your IDE (e.g., VSCode or IntelliJ).
3. Locate the file:  
   GameFrame.java
4. Run GameFrame.java (this will launch the game in a new window).

---

## Controls

| Action | Key |
|--------|-----|
| Move Up | ⬆️ Arrow |
| Move Down | ⬇️ Arrow |
| Shoot | Spacebar |
| Pause | P |
| Resume | R |

---

## Scoring System

- +1 point for every zombie killed.  
- An all-time high score is automatically saved, even after the game is closed.

---

## Features to Test

- Shooting enemies (`⬆️⬇️` to move, `Space` to shoot)  
- Shooting power-ups  
- Pausing (`P`) and resuming (`R`)  
- Countdown timer display  
- Persistent high score between sessions  

---