package com.example.battlebots;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.ImageView;

import java.io.InputStream;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * ImageLoader refactored to use ExecutorService and Handler, 
 * replacing the deprecated AsyncTask.
 */
public class ImageLoader {
    
    // Static executor and handler to reuse threads across the app
    private static final ExecutorService executor = Executors.newSingleThreadExecutor();
    private static final Handler handler = new Handler(Looper.getMainLooper());

    /**
     * Loads an image from a URL into an ImageView asynchronously.
     * @param urlString The web URL of the image.
     * @param imageView The target ImageView.
     */
    public static void loadImage(String urlString, ImageView imageView) {
        if (urlString == null || urlString.isEmpty() || imageView == null) return;

        executor.execute(() -> {
            try {
                InputStream inputStream = new URL(urlString).openStream();
                final Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                
                // Switch back to the UI thread to update the view
                handler.post(() -> {
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                });
            } catch (Exception e) {
                Log.e("ImageLoader", "Error loading image from URL: " + urlString, e);
            }
        });
    }
}
