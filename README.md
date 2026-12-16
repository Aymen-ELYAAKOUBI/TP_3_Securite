# Android REST API client — posts and users

An Android application that demonstrates consuming a REST API with Retrofit and Kotlin coroutines. The app includes models, adapters and UI fragments for displaying users and posts, adding posts and deleting posts through the JSONPlaceholder API.

## Technology stack

- Kotlin and Android SDK
- Retrofit and Gson
- Kotlin Coroutines
- AndroidX Fragments and XML layouts

## Features represented in the source

- Retrieve a list of users from the API.
- Retrieve a list of posts.
- Submit a new post request.
- Send a delete request for a post ID.
- Present users and posts through dedicated fragments and adapters.

## Project structure

- `network/ApiService.kt` — API endpoint definitions.
- `network/RetrofitClient.kt` — Retrofit setup and base URL.
- `model/` — user, post and post-request data classes.
- `ui/PostsFragment.kt` — posts screen.
- `ui/UsersFragment.kt` — users screen.
- `ui/AddPostFragment.kt` — post creation screen.
- `adapter/` — list and pager adapters.

## Run locally

1. Open the project in Android Studio.
2. Allow Gradle to sync.
3. Run the `app` configuration on an Android device or emulator with internet access.

The configured API base URL is `https://jsonplaceholder.typicode.com/`. JSONPlaceholder is a demo REST API; write operations are simulated by the service and should not be treated as persistent production data.

## Author

Aymen ELYAAKOUBI · [GitHub](https://github.com/Aymen-ELYAAKOUBI)
