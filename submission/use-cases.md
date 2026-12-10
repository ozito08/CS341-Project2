# Game World use cases

The primary actor is the player. The animation timer drives autonomous movement while the window is open.

## UC-01 · Open Game World

- **Precondition** — The player has a graphical desktop and a supported Java runtime.
- **Main flow** — The player launches the application. The window displays A, B, C, and D using the supplied sprites. A has a blue outline, receives arrow input, and waits for it. B and C begin their patrols, and D remains idle.
- **Postcondition** — All four objects are available for selection.

## UC-02 · Change the selected object

- **Precondition** — The window is open and focused.
- **Main flow** — The player presses Tab. The outline moves to the next object, which accepts manual input. The previous selection resumes its default behavior.
- **Alternate flows** — Tab on D returns the outline to A. Holding Tab advances once until the player releases it and presses it again.
- **Postcondition** — Exactly one sprite is outlined and receives arrow input.

## UC-03 · Move the selected object

- **Precondition** — A sprite is selected and the window is focused.
- **Main flow** — The player holds an allowed arrow key. On each animation tick, the sprite faces that direction and moves toward the corresponding edge. The player releases the key and the sprite stops.
- **Alternate flows** — A accepts Up and Down. C accepts Left and Right. B and D accept all four arrows. A disallowed arrow by itself leaves the sprite in place. If several allowed arrows are held, the most recently pressed allowed arrow takes precedence. When a sprite reaches the edge, it stops at the boundary and can move away with another allowed direction.
- **Postcondition** — The sprite remains selected and keeps its most recent facing.

## UC-04 · Continue autonomous movement

- **Precondition** — An object is deselected and animation ticks are running.
- **Main flow** — A alternates between down and up at the vertical edges. B cycles right, down, left, and up, turning at the edge reached on each leg. C alternates between right and left at the horizontal edges. D stays in place.
- **Alternate flow** — Selecting a patrolling sprite pauses its patrol. Deselecting it resumes the same route leg from its current position.
- **Postcondition** — The current selection remains under manual control while other objects follow their default behavior.

## UC-05 · Leave or close the window

- **Precondition** — The window is open.
- **Main flow** — The player switches to another window. Game World clears held-key input so manual movement stops. The player can return and press an arrow to continue.
- **Alternate flow** — The player closes the Game World window. The animation timer stops and the window closes.
