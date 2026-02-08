# Konvert — Play Store Submission Guide

## Pre-Submission Checklist

- [ ] Build signed .aab (see `documentation/BUILD-INSTRUCTIONS.md`)
- [ ] Export store assets (see below)
- [ ] Replace placeholder email in privacy policy with your real support email
- [ ] Host privacy-policy.html at a public URL
- [ ] Copy .aab to `bundle/` folder
- [ ] Generate bundle-checksum.txt

## Step 1: Build the App

```bash
cd product-app

# Generate keystore (first time only)
keytool -genkeypair -v -storetype PKCS12 \
  -keystore release.keystore -alias konvert \
  -keyalg RSA -keysize 2048 -validity 10000 \
  -dname "CN=Konvert, OU=Mobile, O=Konvert, L=Austin, ST=TX, C=US"

# Set env vars
export KEYSTORE_PATH=release.keystore
export KEYSTORE_PASSWORD=<your_password>
export KEY_ALIAS=konvert
export KEY_PASSWORD=<your_password>

# Build
./gradlew clean test lint bundleRelease

# Copy artifacts
cp app/build/outputs/bundle/release/app-release.aab \
   ../Konvert-PlayStore-Submission-v1.0.0/bundle/
sha256sum app/build/outputs/bundle/release/app-release.aab \
   > ../Konvert-PlayStore-Submission-v1.0.0/bundle/bundle-checksum.txt
```

## Step 2: Export Store Assets

### App Icon (512x512 PNG)
1. Open Android Studio → right-click `res/` → New → Image Asset
2. Select Foreground: `drawable/ic_launcher_foreground.xml`
3. Background color: `#006A6A`
4. Export 512x512 PNG → save to `store-assets/icon/app-icon-512.png`

### Feature Graphic (1024x500 PNG)
Create in Canva/Figma:
- Background: `#006A6A`
- App name "Konvert" in white, centered
- Tagline "Convert anything, instantly." below
- Swap arrows icon on the side
- Export 1024x500 PNG → save to `store-assets/graphics/feature-graphic-1024x500.png`

### Screenshots (1080x1920 or similar)
Take screenshots on an emulator (Pixel 7 recommended):
1. Main screen with LENGTH selected, showing a conversion result
2. Main screen with TEMPERATURE category showing °C to °F
3. Settings screen showing theme options
4. Onboarding screen
Save to `store-assets/screenshots/phone/01.png` through `04.png`

## Step 3: Host Privacy Policy

Upload `legal/privacy-policy.html` to any static hosting:
- GitHub Pages
- Firebase Hosting
- Netlify
- Any web server

Note the public URL — you'll need it for the Play Console.

## Step 4: Play Console Setup

### Create App
1. Go to https://play.google.com/console
2. Click "Create app"
3. App name: **Konvert — Unit Converter**
4. Default language: English (United States)
5. App type: App
6. Free/Paid: Free
7. Accept declarations

### Store Listing
1. **Title**: Copy from `store-listing/title.txt`
2. **Short description**: Copy from `store-listing/short-description.txt`
3. **Full description**: Copy from `store-listing/full-description.txt`
4. **App icon**: Upload `store-assets/icon/app-icon-512.png`
5. **Feature graphic**: Upload `store-assets/graphics/feature-graphic-1024x500.png`
6. **Phone screenshots**: Upload all from `store-assets/screenshots/phone/`
7. **App category**: Tools
8. **Contact email**: Your support email

### Content Rating
1. Go to Content rating → Start questionnaire
2. Category: Utility
3. Answer all questions per `store-listing/content-rating-answers.txt`
4. Expected result: Everyone / PEGI 3

### Data Safety
1. Go to Data safety
2. Follow answers in `store-listing/data-safety-answers.txt`
3. Summary: No data collected, no data shared

### Privacy Policy
1. Paste your hosted privacy-policy.html URL

### App Release
1. Go to Production → Create new release
2. Upload `bundle/app-release.aab`
3. Release name: 1.0.0
4. Release notes: Copy from `store-listing/whats-new.txt`
5. Review and roll out

## Step 5: Review Submission

Before clicking "Submit for review", verify:
- [ ] All store listing fields filled
- [ ] Screenshots uploaded (minimum 4)
- [ ] Content rating completed
- [ ] Data safety completed
- [ ] Privacy policy URL entered
- [ ] .aab uploaded
- [ ] Pricing set (Free)
- [ ] Target countries selected

Expected review time: 1-3 days for new apps.
