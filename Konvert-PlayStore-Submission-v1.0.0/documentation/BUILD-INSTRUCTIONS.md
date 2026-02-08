# Build Instructions

## Prerequisites

1. **JDK 17** — Install via sdkman: `sdk install java 17.0.10-tem`
2. **Android SDK** — Install via Android Studio or `sdkmanager`
   - Platform SDK 34
   - Build Tools 34.0.0
   - Command-line Tools
3. **Android Studio** Hedgehog 2023.1.1+ (optional, for IDE builds)

## Environment Setup

Set `ANDROID_HOME`:
```bash
export ANDROID_HOME=$HOME/Android/Sdk
export PATH=$PATH:$ANDROID_HOME/platform-tools
```

## Debug Build

```bash
cd product-app
./gradlew assembleDebug
```

Output: `app/build/outputs/apk/debug/app-debug.apk`

## Release Build (Signed .aab)

### 1. Generate Keystore (first time only)

```bash
keytool -genkeypair \
  -v \
  -storetype PKCS12 \
  -keystore release.keystore \
  -alias konvert \
  -keyalg RSA \
  -keysize 2048 \
  -validity 10000 \
  -dname "CN=Konvert, OU=Mobile, O=Konvert, L=Austin, ST=TX, C=US"
```

### 2. Set Environment Variables

```bash
export KEYSTORE_PATH=release.keystore
export KEYSTORE_PASSWORD=your_password_here
export KEY_ALIAS=konvert
export KEY_PASSWORD=your_key_password_here
```

### 3. Build

```bash
cd product-app
./gradlew clean
./gradlew test
./gradlew lint
./gradlew bundleRelease
```

### 4. Verify Output

```bash
ls -la app/build/outputs/bundle/release/app-release.aab
sha256sum app/build/outputs/bundle/release/app-release.aab
```

## Copy Artifacts to Submission Package

```bash
cp app/build/outputs/bundle/release/app-release.aab \
   ../Konvert-PlayStore-Submission-v1.0.0/bundle/

cp app/build/outputs/mapping/release/mapping.txt \
   ../Konvert-PlayStore-Submission-v1.0.0/bundle/ 2>/dev/null || true

sha256sum app/build/outputs/bundle/release/app-release.aab \
   > ../Konvert-PlayStore-Submission-v1.0.0/bundle/bundle-checksum.txt
```

## Run Tests

```bash
./gradlew test
```

Test results: `app/build/reports/tests/testDebugUnitTest/index.html`

## Lint

```bash
./gradlew lint
```

Lint report: `app/build/reports/lint-results-debug.html`
