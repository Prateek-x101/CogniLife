CogniLife is a journaling application that leverages Gemini 2.5 Flash to transform unstructured text into structured habit data.

Core Architecture

  * Pattern: MVI (Model-View-Intent) + Clean Architecture.
  * Local Persistence: Room Database acting as the "Single Source of Truth" for an Offline-First experience.
  * Dependency Injection: Hilt for modular, testable code.
  * Asynchronous Flow: Kotlin Coroutines and Flow for reactive data streams.

Visual flow
<img width="826" height="253" alt="image" src="https://github.com/user-attachments/assets/a99e104c-6197-4ac6-b1c1-204c2d8421a2" />



