# Thmanyah Task - Android Project

This project is a simple podcast and content explorer built using modern Android development tools. It features a dynamic home screen and a real-time search with debounce.

### 🏛 Architectural Decisions
I went with **Clean Architecture** combined with **MVVM**. I split the project into three main layers:
*   **Data**: All the "dirty" work—Retrofit APIs, JSON DTOs, and the actual repository implementation.
*   **Domain**: The heart of the app. It has the business logic (Use Cases) and pure Kotlin models. It doesn't know about Retrofit or Android.
*   **Presentation**: Where the UI lives. ViewModels manage the state using `StateFlow`, and Jetpack Compose handles the rendering.

I used **Hilt** for Dependency Injection to keep things modular and easy to swap or test.

### 🚀 Challenges Faced
The biggest challenge was the **dynamic JSON structure**. The API returns different ID fields like `podcast_id`, `episode_id`, and `audiobook_id` depending on the item type. I had to write a robust mapper to unify these into a single domain model so the UI could handle them without getting messy.

Another hurdle was the initial Gradle setup. I had some version conflicts between the latest Kotlin plugins and Kapt, so I migrated to **KSP** to make everything work smoothly with the latest Android Studio versions.

### 📈 Possible Improvements
complex.
*   **Architecture Enhancement (MVVM → MVI)**: As a next improvement step, I plan to migrate the presentation layer from MVVM to a unidirectional MVI architecture. This shift will provide better state management, clearer intent handling, improved predictability, and enhanced scalability — especially as the UI grows more dynamic and complex.
*   **Pagination**: The API supports it, but currently, I'm only fetching the first page. Adding "load more" logic would be the next step.
*   **Offline Caching**: Using Room to save the sections would make the app work even without internet.
*   **Shimmer Effects**: Instead of a simple spinner, a shimmer that looks like the actual cards would feel much more "premium."

### ⚖️ Trade-offs Made
*   **Unified Content Model**: I merged podcasts, articles, and episodes into one `ContentItem`. This makes the UI code much simpler, but if we need very specific fields for just articles in the future, I might need to split them back into a sealed class.
*   **Gson over Kotlin Serialization**: I stuck with Gson because it handles the heterogeneous JSON sections a bit more gracefully without requiring a ton of custom serializer boilerplate for a task of this size.

---
*Created by M. Zaher*
