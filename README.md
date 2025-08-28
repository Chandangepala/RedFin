# Transaction Tracker

A mobile Android application that automatically tracks financial transactions by reading SMS messages from banks and UPI services. The app extracts transaction details, categorizes them, and provides comprehensive financial insights.

## Features

### 🔍 SMS Transaction Detection
- **Automatic SMS Reading**: Monitors incoming SMS messages for transaction notifications
- **Multi-Bank Support**: Works with major Indian banks (HDFC, SBI, ICICI, Axis, Kotak, PNB, Canara, Union Bank, Bank of Baroda)
- **UPI Integration**: Detects and processes UPI transaction messages
- **Smart Parsing**: Extracts amount, transaction type, date, and source from SMS content

### 📊 Transaction Management
- **Real-time Tracking**: Automatically captures and stores transaction data
- **Transaction Types**: Distinguishes between Credit and Debit transactions
- **Smart Categorization**: Automatically categorizes transactions into:
  - Shopping (Amazon, Flipkart, Myntra, etc.)
  - Food (Restaurants, Swiggy, Zomato, etc.)
  - Bills (Electricity, Gas, Mobile, Internet, etc.)
  - Transport (Uber, Ola, Fuel, etc.)
  - Entertainment (Movies, Netflix, Prime, etc.)
  - Health (Hospitals, Pharmacy, Medical, etc.)
  - Education (Schools, Colleges, Courses, etc.)
  - Other

### 💰 Financial Insights
- **Balance Overview**: Shows current balance, total credits, and total debits
- **Category Analysis**: Displays spending breakdown by category
- **Transaction History**: Complete list of all transactions with filtering options
- **Statistics**: Detailed financial summaries and trends

### 🛡️ Privacy & Security
- **Local Storage**: All data is stored locally on your device
- **No Cloud Sync**: Your financial data never leaves your device
- **Permission Control**: Only requests necessary SMS reading permissions

## Technical Architecture

### Built With
- **Kotlin**: Primary programming language
- **Jetpack Compose**: Modern UI framework
- **Room Database**: Local data persistence
- **MVVM Architecture**: Clean separation of concerns
- **Coroutines**: Asynchronous programming
- **Material Design 3**: Modern UI components

### Key Components
- **SmsReceiver**: Broadcast receiver for incoming SMS messages
- **SmsParser**: Utility for parsing transaction data from SMS content
- **TransactionViewModel**: Manages transaction data and business logic
- **Room Database**: Local storage for transaction records
- **Navigation**: Bottom navigation with three main screens

## Setup Instructions

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK 24+ (API level 24)
- Kotlin 2.0.21+
- Android device with SMS capabilities

### Installation

1. **Clone the Repository**
   ```bash
   git clone <repository-url>
   cd RedFin
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Open the project folder
   - Wait for Gradle sync to complete

3. **Build and Run**
   - Connect your Android device or start an emulator
   - Click "Run" in Android Studio
   - The app will install and launch on your device

### Permissions Setup

The app requires the following permissions to function:

1. **SMS Read Permission**: Required to read transaction SMS messages
2. **SMS Receive Permission**: Required to receive SMS broadcasts

**Note**: On Android 6.0+ (API 23+), these permissions are requested at runtime. The app will prompt you to grant these permissions when first launched.

### Manual Permission Grant (if needed)
If permissions are not automatically granted:
1. Go to **Settings** > **Apps** > **Transaction Tracker**
2. Tap **Permissions**
3. Enable **SMS** permissions

## Usage Guide

### First Launch
1. **Grant Permissions**: Allow SMS reading permissions when prompted
2. **Wait for Data**: The app will start monitoring incoming SMS messages
3. **View Transactions**: Check the Home screen for transaction summaries

### Navigation
- **Home**: Overview of balance, recent transactions, and category summaries
- **Transactions**: Complete list of all transactions with filtering options
- **Settings**: App settings, permissions, data management, and statistics

### Features Usage

#### Viewing Transactions
- **Home Screen**: Shows recent transactions and balance overview
- **Transactions Screen**: Complete list with detailed information
- **Filter Options**: Filter by transaction type (Credit/Debit) or category

#### Data Management
- **Clear Data**: Remove all transaction records (Settings > Data Management)
- **Export**: Export functionality (planned for future updates)
- **Statistics**: View spending patterns and financial summaries

#### Permissions
- **Check Status**: View current permission status in Settings
- **Grant Access**: Navigate to app settings if permissions are needed

## Supported SMS Formats

The app recognizes various SMS formats from Indian banks and UPI services:

### Bank Transaction Examples
```
HDFC Bank: Rs.1,000 debited from A/c XX1234 on 15-12-2024 at 14:30
SBI: Amount Rs.500 credited to your A/c XX5678 on 15-12-2024
ICICI: Rs.2,500 debited from your card XX9999 on 15-12-2024
```

### UPI Transaction Examples
```
UPI: Rs.150 paid to merchant@upi on 15-12-2024 at 14:30
UPI Ref: 1234567890, Rs.200 debited from your account
```

## Privacy & Data Security

### Data Storage
- **Local Only**: All transaction data is stored locally on your device
- **No Internet**: The app does not require internet connection
- **No Cloud**: Data is never uploaded to external servers

### Permissions
- **SMS Read**: Only reads SMS messages to extract transaction data
- **No Other Access**: Does not access contacts, location, or other sensitive data

### Data Usage
- **Transaction Data**: Only stores financial transaction information
- **No Personal Info**: Does not collect or store personal information
- **No Tracking**: No analytics or tracking of user behavior

## Troubleshooting

### Common Issues

#### No Transactions Showing
1. **Check Permissions**: Ensure SMS permissions are granted
2. **Wait for SMS**: The app only processes new SMS messages
3. **Check SMS Format**: Verify that your bank sends transaction SMS

#### App Not Receiving SMS
1. **Restart App**: Close and reopen the application
2. **Check Permissions**: Verify SMS permissions in device settings
3. **Reboot Device**: Restart your Android device

#### Parsing Issues
1. **SMS Format**: Some banks may use different SMS formats
2. **Update App**: Check for app updates that may improve parsing
3. **Report Issue**: Contact support with SMS examples for improvement

### Performance Tips
- **Regular Updates**: Keep the app updated for best performance
- **Clear Cache**: Clear app cache if experiencing slowdowns
- **Restart Periodically**: Restart the app weekly for optimal performance

## Future Enhancements

### Planned Features
- **Export Functionality**: Export transactions to CSV/PDF
- **Budget Tracking**: Set and monitor spending budgets
- **Charts & Graphs**: Visual representation of spending patterns
- **Multiple Currencies**: Support for different currencies
- **Backup & Restore**: Local backup and restore functionality
- **Custom Categories**: User-defined transaction categories

### Technical Improvements
- **Enhanced Parsing**: Improved SMS parsing algorithms
- **Offline Mode**: Better offline functionality
- **Performance**: Optimized database queries and UI rendering
- **Accessibility**: Improved accessibility features

## Contributing

### Development Setup
1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

### Code Style
- Follow Kotlin coding conventions
- Use meaningful variable and function names
- Add comments for complex logic
- Follow Material Design guidelines for UI

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For support, questions, or feature requests:
- Create an issue in the GitHub repository
- Contact the development team
- Check the troubleshooting section above

## Disclaimer

This app is designed for personal use and financial tracking. It is not a substitute for professional financial advice. Always verify transaction details with your bank or financial institution. The developers are not responsible for any financial decisions made based on the app's data.

---

**Version**: 1.0.0  
**Last Updated**: December 2024  
**Compatibility**: Android 7.0+ (API 24+)
