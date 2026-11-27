# TrustCall

**TrustCall** is a voice-first, bilingual (English & Hindi) live scam-call guard for elderly users in India. It detects common phone-scam patterns in real time—such as Digital Arrest threats, Bank KYC/remote-access traps, and Courier/Customs UPI demands—and responds with clear, high-contrast visual overlays, spoken warnings, stress analysis, and an Emergency SOS alert.

## Installation Guide

Follow these steps to set up **TrustCall** on your Android device:

1. **Download the APK:** Download `TrustCall.apk` from GitHub to your phone.
2. **Install the APK:** Locate the downloaded file and install it on your device.
3. **Launch the App:** Once installed, open and use the **TrustCall** app.

### Detailed GitHub Release Installation Steps

1. Navigate to the repository on GitHub.
2. Locate the **Releases** section on the right-hand side of the page.
3. Click on the latest release to view the available assets.
4. Download the `TrustCall.apk` file associated with the release.
5. Once the download is complete, locate `TrustCall.apk` in your device's file manager and tap on it to start the installation.
6. If prompted, grant permission to install apps from unknown sources.
7. After the installation finishes, launch **TrustCall** directly from your app drawer.

## How to Demo

1. **Choose Language:** On the Home screen, toggle between **English** and **हिंदी**.
2. **Try Voice Commands:** Tap **Voice commands** and say `"start digital arrest"`, `"start bank call"`, `"start courier"`, `"family call"`, `"is this call real"`, or `"hang up"` (or in Hindi: `"डिजिटल अरेस्ट"`, `"बैंक कॉल"`, `"कूरियर"`, `"फैमिली कॉल"`, `"क्या यह कॉल सही है"`, `"फ़ोन काट दो"`).
3. **Run Demo Scenarios:** Tap **Start Demo Call** and select:
   - **A — Digital Arrest:** Escalates to **Careful** (amber overlay + warning), then **Danger** (red overlay + spoken warning + family alert to Rohan).
   - **B — Bank KYC:** Demonstrates fake bank officer, account block urgency, Quick Support remote access, and OTP/PIN demand.
   - **C — Courier Fine:** Demonstrates customs parcel + UPI fine scam.
   - **D — Family Call (safe):** Normal conversation that stays **Safe** with zero warnings.
4. **Test Live Mic / Manual Input:** Tap **Live Mic Mode** to speak live as a caller, or type phrases like `"Tell me your OTP"` into **Type what the caller said** to test the detection engine without a microphone.
5. **Review Summary:** Tap **Hang up** or **End call** to see the risk score, caught signals with triggering phrases, 3 safety rules (including helpline **1930**), and **Read aloud**.

## Environment Variables

- `.env` is optional. See `.env.example`:
  - `APP_NAME=TrustCall`
  - **No API keys needed** — on-device detection runs locally with zero network calls.
