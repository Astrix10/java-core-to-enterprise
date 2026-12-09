# Java Platform Playground

The playground is a self-contained interactive HTML lesson for Chapter 1.

## Open it

### Option 1 — Run locally (recommended)

1. Clone or download this repository.
2. Navigate to this file:

   `01-core-java-fundamentals/01-java-platform/simulations/java-platform-playground.html`

3. Double-click the HTML file or open it in Chrome, Edge, Firefox, or another modern browser.

It works offline. No npm install, server, external library, or network request is required.

### Option 2 — Open from GitHub

GitHub's normal file preview displays HTML source; it does not execute the page as an interactive website. Use the local method above, or configure GitHub Pages for this repository if you want a hosted browser URL.

## What is inside?

1. **Compile & run:** step through source code, javac, class files, class loading, linking/initialization, and execution.
2. **Class lifecycle:** inspect loading, verification, preparation, resolution, initialization, and an illustrative static field changing from its default value to its explicit initializer value.
3. **Interpreter & JIT:** simulate repeated method invocations and a teaching-only hot-code threshold.
4. **Command-line arguments:** edit a Java launch command and inspect the class name and String array passed to main.

## Controls

- Select any of the four tabs.
- Use Next / Previous / Reset controls to step through lifecycle stages.
- Run one or ten method invocations in the JIT model.
- Edit the launcher command and select Parse command.
- Switch between the Nebula dark theme and the light theme.

## Accuracy and accessibility

These simulations are conceptual teaching models. They are not connected to a live JVM and do not claim to reproduce a particular HotSpot compilation threshold or internal scheduling policy.

The page is responsive, uses no external scripts, and respects the browser's reduced-motion preference.
