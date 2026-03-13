package com.example.saucelong;

import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.OutputStream;

public class HomeActivity extends AppCompatActivity {
    Bitmap finalImage;
    Button saucify;
    Button save;
    EditText editTextLength, editTextName;
    int objectLength;
    double result;
    String objectName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //hiding action  bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        //assigning variables
        saucify = findViewById(R.id.saucify);
        editTextName = findViewById(R.id.objectName);
        editTextLength = findViewById(R.id.objectLength);
        save = findViewById(R.id.save);

        saucify.setOnClickListener(view -> {
            objectName = editTextName.getText().toString();

            if (objectName.trim().isEmpty()) {
                editTextName.setError("Please enter a name");
                return;
            }

            //new - character limit
            if (objectName.trim().length() > 30) {
                editTextName.setError("Too long for sauce :(");
                return;
            }

            String lengthInput = editTextLength.getText().toString().trim();

            if (lengthInput.isEmpty()) {
                editTextLength.setError("Enter a number");
                return;
            }

            objectLength = Integer.parseInt(lengthInput);

            if (objectLength < 0) {
                editTextLength.setError("Please enter a positive number");
                return;
            }

            //logic
            result = Math.round((objectLength / 2.40) * 10.0) / 10.0;

            //dynamic text
            String text = objectName + " is " + result;

            //loading image in not so big
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = 4;
            Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.result2, options);

            //debugging
            if (bitmap == null) {
                Toast.makeText(this, "Image failed to load", Toast.LENGTH_SHORT).show();
                return;
            }


            //making it editable
            Bitmap mutable = bitmap.copy(Bitmap.Config.ARGB_8888, true);

            //attaching canvas
            Canvas canvas = new Canvas(mutable);

            //scalable text size for display issues
            float textSize = mutable.getWidth() * 0.065f;

            //TEXT BORDER
            Paint strokePaint = new Paint();
            strokePaint.setColor(Color.BLACK);
            strokePaint.setTextSize(textSize);
            strokePaint.setStyle(Paint.Style.STROKE);
            strokePaint.setStrokeWidth(3);
            strokePaint.setAntiAlias(true);
            strokePaint.setTypeface(Typeface.SANS_SERIF);

            //filling paint
            Paint paint = new Paint();
            paint.setColor(Color.parseColor("#D60F0F"));
            paint.setTextSize(textSize);
            paint.setAntiAlias(true);
            paint.setTypeface(Typeface.SANS_SERIF);

            //measurements
            float startX = mutable.getWidth() * 0.20F;
            float startY = mutable.getHeight() * 0.20F;

            //static layout & drawing
            int maxWidth = (int) (mutable.getWidth() - startX * 2);

            TextPaint strokeTextPaint = new TextPaint(strokePaint);
            StaticLayout strokeLayout = StaticLayout.Builder
                    .obtain(text, 0, text.length(), strokeTextPaint, maxWidth)
                    .setAlignment(Layout.Alignment.ALIGN_CENTER)
                    .setIncludePad(false)
                    .build();

            TextPaint fillTextPaint = new TextPaint(paint);
            StaticLayout fillLayout = StaticLayout.Builder
                    .obtain(text, 0, text.length(), fillTextPaint, maxWidth)
                    .setAlignment(Layout.Alignment.ALIGN_CENTER)
                    .setIncludePad(false)
                    .build();

            //canvas update
            canvas.save();
            canvas.translate(startX, startY);
            strokeLayout.draw(canvas);
            canvas.restore();

            canvas.save();
            canvas.translate(startX, startY);
            fillLayout.draw(canvas);
            canvas.restore();

            //show img
            ImageView imageview = findViewById(R.id.imageView);
            finalImage = mutable;
            imageview.setImageBitmap(finalImage);

            //reset onclick
            editTextName.setText("");
            editTextLength.setText("");

        });

        save.setOnClickListener(View -> {
            //saving
            ContentValues values = new ContentValues();
            values.put(MediaStore.Images.Media.DISPLAY_NAME, "saucelong_" +
                    System.currentTimeMillis() + ".png");
            values.put(MediaStore.Images.Media.RELATIVE_PATH,
                    Environment.DIRECTORY_PICTURES + "/SauceLong");

            Uri uri = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                    values);

            try {
                OutputStream out = getContentResolver().openOutputStream(uri);

                if (finalImage == null) {
                    Toast.makeText(this, "Generate a sauce first!", Toast.LENGTH_SHORT).show();
                    return;
                }

                finalImage.compress(Bitmap.CompressFormat.PNG, 100, out);
                out.close();
                Toast.makeText(this, "Sauce has been saved...", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                e.printStackTrace();
            }

        });

    }
}


