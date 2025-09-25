# Quotes & Motivation App

A modern Android application that provides daily inspirational quotes, with features for saving favorites, categorized browsing, and daily notifications.

## Features

- **Quote Library**: Browse through a collection of inspirational, love, life, and funny quotes
- **Favorites**: Save your favorite quotes for quick access
- **Categories**: Browse quotes by category (Inspirational, Love, Life, Funny)
- **Search**: Find quotes containing specific words or phrases
- **Share & Copy**: Easily share quotes with friends or copy to clipboard
- **Daily Notifications**: Receive a random motivational quote each day

## Technical Implementation

- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room for local storage of quotes
- **UI Components**: Material Design components
- **Background Processing**: WorkManager for scheduling daily notifications
- **Kotlin**: 100% Kotlin implementation

## Getting Started

1. Clone the repository
2. Open the project in Android Studio
3. Build and run the application

## Project Structure

- **data**: Contains Room database, entities, and DAOs
- **ui**: Contains activities, fragments, adapters, and ViewModels
- **notification**: Contains WorkManager implementation for daily notifications

## Dependencies

- AndroidX Core and AppCompat
- Material Components
- Room Database
- WorkManager
- Navigation Components
- Lifecycle Components

## License

This project is licensed under the MIT License - see the LICENSE file for details.