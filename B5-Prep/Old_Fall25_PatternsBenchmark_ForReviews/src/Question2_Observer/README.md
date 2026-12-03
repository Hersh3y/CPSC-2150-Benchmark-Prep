# Observer · Message displays

Observer lets a subject send updates through a shared callback to the objects
currently subscribed to it.

`Message` receives new text. A subscriber displays it in either binary or
Morse code. Use the converters in `Util` for the display text. A display
begins receiving updates when the caller registers it and stops when the
caller removes it.

Start with `Message` and `IObserver`. The tests use
`void update(String message)`, `BinaryObserver`, and `MorseCodeObserver`
in `Observers`. Each display takes a `Message` when created. Finish the
subscription changes in `Q2_Driver` so all three messages go to the intended
displays.

Run `./gradlew runObserver` and `./gradlew test --tests '*ObserverTest'`.
