# Text Echo Application

This application was created to complete the Joist Android Developer take-home test.  
It is a simple text echo app that validates user input with a simulated server response.

## Requirements
- Android Studio
- Minimum SDK: 26
- Kotlin

## Setup
1. Clone the repository or unzip the provided project.
2. Open the project in Android Studio.
3. Build and run the app on an emulator or physical device.

All required configurations and dependencies are already included in the Gradle files, so no additional setup is needed.

## Features
- Input field and submit button
- Simulated validation using a random boolean
- Success: shows the entered text in blue and updates the image
- Failure: shows an error message in red and updates the image

## Testing
Unit tests are included to validate:
- Successful validation scenario
- Failed validation scenario
- Edge cases with input handling

## Notes
- The project was intentionally kept simple to align with the requirements.
- An image change was added to improve user feedback, while keeping the app lightweight.
