# Smart Expense Tracker MVP 💰

A modern Android expense tracking application with voice input and automatic SMS transaction detection.

## 🎯 Features

### Core Functionality
- ✅ **Voice Input** - Record expenses by speaking (e.g., "I spent 50 pounds on groceries")
- ✅ **SMS Parsing** - Automatically detect bank transaction SMS messages and create draft expenses
- ✅ **Manual Entry** - Add, edit, and delete expenses manually
- ✅ **Dashboard** - View monthly spending totals and recent transactions
- ✅ **Categories** - Pre-configured categories (Groceries, Transport, Food & Drinks, etc.) with add/edit/delete
- ✅ **Accounts** - Manage multiple payment accounts (Cash, Credit Card, Bank Account)
- ✅ **Drafts** - Review and confirm SMS-detected expenses before finalizing

### Technical Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose + Material 3
- **Database**: Room (SQLite)
- **Dependency Injection**: Hilt
- **Architecture**: MVVM with Repository pattern
- **Voice Recognition**: Android SpeechRecognizer API
- **SMS Detection**: BroadcastReceiver for SMS_RECEIVED
- **Navigation**: Jetpack Navigation Compose

## 📱 App Structure

### Package Organization
```
com.atta.expensetracker/
├── data/
│   ├── entity/          # Room entities (Expense, Category, Account)
│   ├── dao/             # Data Access Objects
│   ├── database/        # Database and Converters
│   └── repository/      # Repository layer
├── ui/
│   ├── screens/         # Compose screens
│   ├── viewmodel/       # ViewModels
│   ├── navigation/      # Navigation setup
│   └── theme/           # Material 3 theming
├── receiver/            # SMS BroadcastReceiver
├── utils/               # Utilities (Voice & SMS parsing)
├── di/                  # Hilt modules
└── ExpenseTrackerApp    # Application class
```

### Screens
1. **Onboarding** - Permission requests (SMS, Microphone, Notifications)
2. **Dashboard** - Monthly totals, recent transactions, quick navigation
3. **Add Expense** - Manual or voice input with category/account selection
4. **Edit Expense** - Modify existing expenses or confirm SMS drafts
5. **Drafts** - Review SMS-detected transactions
6. **Categories** - Manage expense categories
7. **Accounts** - Manage payment accounts

## 🗄️ Database Schema

### Expense Entity
```kotlin
- id: Long (PK)
- amount: Double
- categoryId: Long (FK)
- accountId: Long (FK)
- description: String
- merchant: String
- date: Long (timestamp)
- source: ExpenseSource (MANUAL, VOICE, SMS)
- status: ExpenseStatus (DRAFT, CONFIRMED)
- rawSmsText: String?
- createdAt: Long
- updatedAt: Long
```

### Category Entity
```kotlin
- id: Long (PK)
- name: String
- icon: String (emoji)
- color: String (hex)
- isDefault: Boolean
- createdAt: Long
```

### Account Entity
```kotlin
- id: Long (PK)
- name: String
- type: String
- icon: String (emoji)
- color: String (hex)
- isDefault: Boolean
- createdAt: Long
```

## 🎤 Voice Recognition

The app uses Android's SpeechRecognizer API to convert speech to text, then parses the text to extract:
- **Amount**: Numeric value (e.g., "50", "25.99")
- **Category**: Keywords like "groceries", "transport", "coffee"
- **Description**: Cleaned text without currency words

Example voice inputs:
- "I spent 50 pounds on groceries"
- "Paid 25 for coffee"
- "200 pounds rent"

## 📱 SMS Transaction Detection

The SMS receiver automatically detects bank transaction messages by:

1. **Sender Analysis**: Checks if sender contains bank keywords
2. **Message Parsing**: Extracts amount, merchant, and account info
3. **Category Suggestion**: Suggests category based on merchant name
4. **Draft Creation**: Creates a draft expense for user review

### Supported SMS Patterns
- "You spent £50.00 at Tesco on 24/10/2023"
- "Payment of GBP 25.50 to Starbucks from a/c ****1234"
- "£100 debited from your account for Netflix"

### Bank Keywords Detected
- HSBC, Barclays, Lloyds, NatWest, RBS, Santander
- Nationwide, Halifax, TSB, Monzo, Revolut, Starling
- And more...

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 34
- Gradle 8.2+
- JDK 17

### Build Instructions

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd ExpenseTracker
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the project directory

3. **Sync Gradle**
   - Android Studio will automatically sync Gradle
   - Wait for dependencies to download

4. **Run the app**
   - Connect an Android device or start an emulator
   - Click "Run" (▶️) or press Shift+F10

### Required Permissions
The app requests the following runtime permissions:
- `RECORD_AUDIO` - For voice input
- `READ_SMS` - To read bank transaction messages
- `RECEIVE_SMS` - To receive real-time SMS notifications
- `POST_NOTIFICATIONS` - For Android 13+ notification support

## 📋 Default Data

### Pre-configured Categories
- 🛒 Groceries (Green)
- 🚗 Transport (Blue)
- 🍔 Food & Drinks (Orange)
- 🏠 Rent & Bills (Red)
- 🎬 Entertainment (Purple)
- 💊 Health (Cyan)
- 🛍️ Shopping (Pink)
- 📂 Others (Grey)

### Pre-configured Accounts
- 💵 Cash (Green)
- 💳 Credit Card (Blue)
- 🏦 Bank Account (Orange)

## 🧪 Testing the App

### Test Voice Input
1. Open Add Expense screen
2. Tap the microphone button
3. Speak: "I spent 50 pounds on groceries"
4. Verify amount and category are auto-filled

### Test SMS Detection
1. Grant SMS permissions
2. Send a test SMS from another device:
   ```
   HSBC: You spent £25.00 at Starbucks on 24/10/2023. A/c ****1234
   ```
3. Check Drafts screen for the new draft expense
4. Review and confirm the transaction

### Test Manual Entry
1. Tap + button on Dashboard
2. Enter amount, select category and account
3. Add description and merchant (optional)
4. Save and verify on Dashboard

## 📊 Future Enhancements (Post-MVP)

- [ ] Cloud backup & sync
- [ ] Budget goals and alerts
- [ ] AI-based expense categorization
- [ ] Multi-currency support
- [ ] Export to CSV/PDF
- [ ] Recurring expenses
- [ ] Analytics with charts (pie, bar, line)
- [ ] Receipt photo attachment
- [ ] Bill splitting
- [ ] Widgets

## 🏗️ Architecture

The app follows Clean Architecture principles with MVVM pattern:

```
UI Layer (Compose) 
    ↓
ViewModel Layer
    ↓
Repository Layer
    ↓
Data Source (Room)
```

### Key Design Decisions

1. **Jetpack Compose** - Modern declarative UI framework
2. **Room Database** - Local-first, offline-capable
3. **Hilt** - Compile-time dependency injection for better performance
4. **StateFlow** - Reactive data streams with lifecycle awareness
5. **Material 3** - Latest Material Design guidelines

## 🔒 Privacy & Security

- All data stored locally on device
- No cloud sync in MVP (can be added later)
- SMS messages are only read, never sent
- Permissions can be revoked anytime in Android Settings
- No analytics or tracking in MVP

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📧 Support

For issues or questions, please create an issue in the GitHub repository.

---

**Built with ❤️ using Kotlin and Jetpack Compose**
