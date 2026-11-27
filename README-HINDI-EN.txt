NEET MOCK TEST - CODEMAGIC APK BUILD

1. Extract this ZIP.
2. Upload all files/folders inside this folder to a NEW GitHub repository.
   Important: codemagic.yaml and settings.gradle must be at repository root.
3. Sign in to https://codemagic.io/ and connect that GitHub repository.
4. Select workflow: neet-mock-test-android
5. Start a build. When it finishes, download the APK from the Artifacts section.

Before building:
- Open codemagic.yaml and replace YOUR_EMAIL@example.com with your email address,
  or remove the publishing section if you do not want email notifications.
- This configuration creates an unsigned release APK suitable for testing/installing
  after enabling installation from your browser/file manager if Android asks.
- For a public Play Store release, configure Android signing credentials in Codemagic.
- The Android project uses a WebView wrapper and includes the local mock-test HTML.

NOTE:
This is a cloud build configuration, not an APK itself. The cloud service must access
your GitHub repository and run the build. The first build may take several minutes.
