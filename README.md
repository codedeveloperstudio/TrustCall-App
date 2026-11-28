# TrustCall

**TrustCall** is a voice-first, multi-language live scam-call guard designed for **Android phones and tablets**. Built with adaptive layouts, a high-contrast Light & Dark Blue theme, and large accessible controls, it detects common Indian phone-scam patterns in real time—such as Digital Arrest threats, Bank KYC/remote-access traps, and Courier/Customs UPI demands—and responds with clear visual overlays, spoken warnings, stress analysis, one-tap **Cyber Crime Helpline (1930)** dialing, and an Emergency SOS alert.

## Supported Devices & Languages

- **Devices:** Optimized with responsive layouts for both **Android phones** and **tablets**.
- **11 Languages:** **English**, **हिंदी** (Hindi), **తెలుగు** (Telugu), **தமிழ்** (Tamil), **മലയാളം** (Malayalam), **मराठी** (Marathi), **ગુજરાતી** (Gujarati), **ಕನ್ನಡ** (Kannada), **বাংলা** (Bengali), **ਪੰਜਾਬੀ** (Punjabi), and **ଓଡ଼ିଆ** (Odia).

## Key Features

- **Guard ON / OFF Toggle:** Instantly enable or pause scam-call monitoring directly from the home Guard card.
- **Careful & Danger Warning Overlays:** Real-time risk scoring triggers full-screen amber (**Careful**) and red (**Danger**) alerts with spoken warnings, **Hang up**, and **I know this caller** actions.
- **One-Tap Cyber Crime Helpline (1930):** Immediate access to India's official cyber crime reporting helpline directly from the Danger alert overlay.
- **Emergency SOS & Family Alert:** Configure a trusted family contact (SMS or Call) and receive automatic family alert prompts during high-risk calls.
- **Live Mic, Demo Calls & Voice Commands:** Test scenarios hands-free with voice commands or live microphone input, plus on-screen Privacy Mode and 30-day call safety stats.

## Installation Guide

Follow either method below to install **TrustCall** on your Android phone or tablet:

### Quick Steps

1. **Download the APK:** Download `TrustCall.apk` using **Method 1 (GitHub)** or **Method 2 (Demo Website)** below.
2. **Install the APK:** Locate the downloaded `TrustCall.apk` file and tap to install it on your Android phone or tablet (grant permission to install from unknown sources if prompted).
3. **Launch the App:** Once installed, open and use **TrustCall** directly from your app drawer.

### Method 1: Download from GitHub Releases

1. Navigate to the repository on GitHub.
2. Locate the **Releases** section on the right-hand side of the page.
3. Click on the latest release to view the available assets.
4. Download the `TrustCall.apk` file associated with the release to your Android phone or tablet.
5. Locate `TrustCall.apk` in your device's file manager and tap on it to initiate the installation.
6. If prompted, grant permission to install apps from unknown sources.
7. After installation finishes, launch **TrustCall** directly from your app drawer.

### Method 2: Download from the TrustCall Demo Website

1. On your Android phone or tablet, open a web browser and go to **[https://trustcalldemo.vercel.app](https://trustcalldemo.vercel.app)**.
2. On the website, download the **TrustCall** demo application (`TrustCall.apk`) to your device.
3. Once the download completes, tap the downloaded APK file in your browser downloads or device file manager.
4. If prompted, allow installation from unknown sources in your device settings and tap **Install**.
5. After installation finishes, open **TrustCall** from your home screen or app drawer.

## How to Demo

1. **Choose Language & Theme:** On the Home screen, open the language picker (or tap the quick pills) to switch across **11 languages**, and toggle between **Light** and **Dark** blue themes.
2. **Toggle Guard ON / OFF:** Use the switch on the **Guard** card to turn protection ON or pause it anytime.
3. **Try Voice Commands:** Tap **Voice commands** and say `"start digital arrest"`, `"start bank call"`, `"start courier"`, `"family call"`, `"is this call real"`, or `"hang up"` (or use localized commands such as Hindi `"डिजिटल अरेस्ट"`, `"बैंक कॉल"`, `"कूरियर"`, `"फैमिली कॉल"`, `"क्या यह कॉल सही है"`, `"फ़ोन काट दो"`).
4. **Run Demo Scenarios:** Tap **Start Demo Call** and select:
   - **A — Digital Arrest:** Escalates to **Careful** (amber overlay + warning), then **Danger** (red overlay with **Call Cyber Crime Helpline (1930)** button, spoken warning, and family alert).
   - **B — Bank KYC:** Demonstrates fake bank officer, account block urgency, Quick Support remote access, and OTP/PIN demand.
   - **C — Courier Fine:** Demonstrates customs parcel + UPI fine scam.
   - **D — Family Call (safe):** Normal conversation that stays **Safe** with zero warnings.
5. **Test Live Mic / Manual Input:** Tap **Live Mic Mode** to speak live as a caller, or type phrases like `"Tell me your OTP"` into **Type what the caller said** to test detection without a microphone.
6. **Review Summary:** Tap **Hang up** or **End call** to view the risk score, caught signals with triggering phrases, 3 golden safety rules (including helpline **1930**), and **Read aloud**.

## Environment Variables

- `.env` is optional. See `.env.example`:
  - `APP_NAME=TrustCall`
  - **No API keys needed** — on-device scam detection runs locally with zero required external API keys.
