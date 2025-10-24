# Smart Expense Tracker MVP (Voice + SMS)

A modern Android expense tracking app built with Jetpack Compose that helps users track monthly expenses automatically using voice input, SMS parsing, and manual entry.

## Features Implemented

### ✅ Core Features
- **Voice Input**: Tap mic button → user speaks an expense → parse and save
- **SMS Parsing**: Automatically detect bank transaction messages and create draft expenses
- **Manual Entry**: Add/edit expenses directly with full form validation
- **Expense Management**: Complete CRUD operations for expenses
- **Categories**: Default categories with custom color coding
- **Accounts**: Multiple account types (Cash, Credit Card, Bank Account, etc.)
- **Dashboard**: Monthly spending overview with pie charts and statistics
- **Draft Management**: Review and confirm SMS-detected expenses

### ✅ Technical Implementation
- **Language**: Kotlin
- **UI**: Jetpack Compose + Material 3
- **Database**: Room (SQLite) with proper entity relationships
- **Dependency Injection**: Hilt
- **Architecture**: MVVM with Repository pattern
- **Navigation**: Compose Navigation
- **Charts**: Custom pie chart implementation
- **Voice Recognition**: Android SpeechRecognizer integration
- **SMS Processing**: BroadcastReceiver with regex parsing

## Project Structure

```
app/src/main/java/com/atta/expensetracker/
├── data/
│   ├── entity/           # Room database entities
│   │   ├── Expense.kt
│   │   ├── Category.kt
│   │   └── Account.kt
│   ├── dao/              # Data Access Objects
│   │   ├── ExpenseDao.kt
│   │   ├── CategoryDao.kt
│   │   └── AccountDao.kt
│   ├── database/         # Room database setup
│   │   └── ExpenseTrackerDatabase.kt
│   ├── converter/        # Type converters
│   │   └── LocalDateTimeConverter.kt
│   └── repository/       # Repository layer
│       ├── ExpenseRepository.kt
│       ├── CategoryRepository.kt
│       └── AccountRepository.kt
├── ui/
│   ├── screen/           # Compose screens
│   │   ├── DashboardScreen.kt
│   │   ├── AddExpenseScreen.kt
│   │   ├── CategoriesScreen.kt
│   │   ├── AccountsScreen.kt
│   │   ├── DraftsScreen.kt
│   │   └── SettingsScreen.kt
│   ├── components/       # Reusable UI components
│   │   ├── ExpenseCard.kt
│   │   ├── QuickStatsCard.kt
│   │   ├── MonthlyChart.kt
│   │   └── VoiceInputButton.kt
│   ├── viewmodel/        # ViewModels
│   │   ├── DashboardViewModel.kt
│   │   ├── AddExpenseViewModel.kt
│   │   ├── CategoriesViewModel.kt
│   │   └── AccountsViewModel.kt
│   ├── navigation/       # Navigation setup
│   │   └── ExpenseTrackerNavigation.kt
│   └── theme/           # Material 3 theming
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
├── service/              # Background services
│   ├── VoiceRecognitionService.kt
│   └── SmsParsingService.kt
├── receiver/             # Broadcast receivers
│   └── SmsReceiver.kt
├── di/                   # Dependency injection
│   └── DatabaseModule.kt
└── MainActivity.kt       # Main activity
```

## Setup Instructions

### 1. Android Studio Setup
1. Open the project in Android Studio
2. Install required SDK versions (API 24+)
3. Sync Gradle files

### 2. Android SDK Configuration
Create a `local.properties` file in the project root:
```properties
sdk.dir=/path/to/your/android/sdk
```

### 3. Permissions
The app requires the following permissions (already configured in AndroidManifest.xml):
- `RECORD_AUDIO` - For voice input
- `READ_SMS` - For reading bank SMS messages
- `RECEIVE_SMS` - For receiving SMS broadcasts

### 4. Build and Run
```bash
./gradlew assembleDebug
```

## Key Features Explained

### Voice Input
- Uses Android's SpeechRecognizer API
- Parses spoken text to extract amount, category, and description
- Simple keyword matching for category detection
- Real-time listening state management

### SMS Parsing
- BroadcastReceiver listens for incoming SMS
- Regex patterns to detect bank transaction messages
- Extracts amount, merchant, and date information
- Creates draft expenses for user review

### Database Design
- **Expenses**: Core entity with amount, category, account, date, description, source, status
- **Categories**: User-defined categories with colors
- **Accounts**: Different account types (Cash, Credit Card, Bank Account, etc.)
- **Relationships**: Proper foreign key relationships and constraints

### UI/UX
- Material 3 design system
- Responsive layouts with proper spacing
- Dark/light theme support
- Intuitive navigation flow
- Real-time data updates with StateFlow

## Remaining Tasks

### 🔄 In Progress
- **Permissions Handling**: Implement runtime permission requests
- **Error Handling**: Add comprehensive error handling and user feedback
- **Testing**: Unit tests and UI tests

### 📋 TODO
- **Voice Service Integration**: Complete voice recognition service integration
- **SMS Pattern Refinement**: Improve SMS parsing patterns for different banks
- **Data Export**: CSV export functionality
- **Onboarding**: First-time user experience
- **Settings Persistence**: Save user preferences
- **Performance Optimization**: Database indexing and query optimization

## Future Enhancements

- Cloud backup and sync
- Budget goals and alerts
- AI-based expense categorization
- Multi-currency support
- Export to PDF
- Widget support
- Wear OS companion app

## Dependencies

Key dependencies used:
- `androidx.compose:compose-bom` - Jetpack Compose
- `androidx.room:room-runtime` - Room database
- `com.google.dagger:hilt-android` - Dependency injection
- `androidx.navigation:navigation-compose` - Navigation
- `com.github.PhilJay:MPAndroidChart` - Charts (alternative to Compose Charts)
- `com.google.accompanist:accompanist-permissions` - Permission handling

## Architecture

The app follows MVVM architecture with:
- **Model**: Room entities and repositories
- **View**: Jetpack Compose UI
- **ViewModel**: State management and business logic
- **Repository**: Data access abstraction
- **Hilt**: Dependency injection

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is licensed under the MIT License - see the LICENSE file for details.