# Signature Invoice — Native Android Studio Project (Kotlin + Jetpack Compose + Room)

## Features
- **100% Offline**: No login, no signup, no cloud billing, no `INTERNET` permission.
- **Room / SQLite Database**: Permanent local storage for Company Profile, Company Logo, Shops, Products (pre-seeded with all 13 Lipton & Supreme products in PKR), Invoices, Invoice Items, and App Settings.
- **Invoice Creation**: Unique invoice numbering, searchable Shop selector + quick Add Shop, dynamic product rows with **PLUS (+)** button, editable invoice-specific rates without modifying saved product defaults, and exact **Percentage (%)** deduction (`Percentage Amount = Products Total * Percentage / 100`, `Grand Total = Products Total - Percentage Amount`).
- **Permanent Invoice History**: Non-destructive `All`, `Last 6 Months`, `Last 1 Year`, and `Older Invoices` filters, plus Edit, Duplicate, Print, Share, and PDF export.
- **Offline PDF & Print**: Android `PdfDocument` + `PrintManager` supporting **A4** and **80mm Thermal** formats with pure white background, black ink text, and zero app controls in the output.
- **Local Backup & Restore**: SHA-256 checksum verified JSON backup & restore via Android Storage Access Framework (no email required).

## Build APK Automatically via GitHub Actions
1. Extract `SignatureInvoice-AndroidSource.zip`.
2. Upload the extracted files directly to the root of a new GitHub repository (make sure `.github/workflows/build-apk.yml` and `settings.gradle.kts` are at the repository root).
3. Open the **Actions** tab on GitHub and run **Build Signature Invoice APK** (or push to `main`/`master`).
4. Download **SignatureInvoice-Debug-APK** (`app-debug.apk`) or **SignatureInvoice-Release-APK** from the workflow run Artifacts.

## Build APK Locally in Android Studio
1. Open **Android Studio** -> **Open** -> select the extracted folder containing `settings.gradle.kts`.
2. Wait for Gradle Sync (JDK 17, Android SDK Platform 35, Gradle 8.9).
3. Select **Build -> Build Bundle(s) / APK(s) -> Build APK(s)** (or run `gradle assembleDebug`).
4. Find the installable APK at `app/build/outputs/apk/debug/app-debug.apk`.
