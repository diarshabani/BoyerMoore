# Boyer–Moore State Search

![Demo](demoGif.gif)

## Overview
Small Java Swing app that demonstrates the Boyer–Moore substring search algorithm (bad character rule) against a single text block containing all 50 U.S. state names. The UI lets you show the text, search for any substring (case-insensitive), and see all starting indices where the pattern appears.

## What was implemented
- `src/BoyerMoore.java`: Builds a bad-character table (ASCII 0–127) and returns every match index with a right-to-left scan and the bad-character shift. Normalizes both text and pattern to lowercase, guards empty or oversized patterns, and shifts by the pattern length after a full hit.
- `src/Main.java`: Swing GUI with three buttons (display text, search, exit), a scrollable text area for output, and an input dialog for the search pattern. Searches reuse the BoyerMoore helper and report either all 0-based indices or a friendly "no matches" message.
- `demoGif.gif`: Animated walkthrough of the UI flow.
- `Assignment.pdf`: Original assignment prompt for context.

## Running locally
1) Compile:
```bash
javac -d out src/BoyerMoore.java src/Main.java
```
2) Run:
```bash
java -cp out Main
```

## Using the app
- Display the text: shows the comma-separated list of all states in the output area.
- Search: enter any substring (e.g., `new`, `ana`, `car`); matching is case-insensitive. The app reports each starting index in the full text where the substring occurs.
- Exit program: closes the window.

## Notes on the algorithm
- Uses only the Boyer–Moore bad character heuristic (no good-suffix rule) as required for the assignment scope.
- Bad-character table stores the rightmost occurrence for each ASCII character; characters missing from the pattern map to `-1`.
- After a full match, the shift moves by the pattern length to continue scanning for additional occurrences.
