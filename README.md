#SAUCELONG

SAUCELONG is a simple Android app that generates a meme-style image based on user input.

Users enter a name and a length value, and the app calculates a result that relays a dynamic text 
onto an image. Then, the generated result can be saved to the user's device gallery.

## Features
- Accepts user input for object name and length
- Calculates a result dynamically
- Draws text directly onto a bitmap using Canvas
- Supports multiline text rendering
- Saves generated images to the device gallery
- Responsive text placement that scales with image size

## Technologies Used
- Java
- Android Studio
- Android Canvas API
- StaticLayout for multiline text
- MediaStore for saving images

## How it works
1. User enters a name and numeric value in inches.
2. The app performs a calculation based on the user's input.
3. The result text is rendered dynamically onto an image using Canvas.
4. The generated image is displayed.
5. The user has the option to save the custom image to their device gallery.


## How to run
1. Clone this repository.
2. Open the project in Android Studio.
3. Build and run the app on an emulator or an android device.

## Future Improvements
- Better text auto-scaling for long input
- Support for multiple measurement units
- Custom font selection
- UI polish and layout improvements

## Screenshot
![SAUCELONG](screenshot.png)