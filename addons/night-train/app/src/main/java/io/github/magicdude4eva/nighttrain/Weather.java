package io.github.magicdude4eva.nighttrain;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/**
 * The weather outside, if the Weather add-on on this TV shares its forecast (this repo's weather-addon.patch).
 * Without it the night stays clear. This app has no network access of its own.
 */
final class Weather {

    private static final Uri NOW = Uri.parse("content://io.github.sumyabazar1.weather.feed/now");
    private static final long EVERY_MS = 30 * 60_000L;

    /** The WMO weather code, or -1 while it is not known. */
    static volatile int code = -1;
    private static volatile long readAt = -EVERY_MS;

    private Weather() { }

    static void refresh(Context context) {
        long up = android.os.SystemClock.elapsedRealtime();
        if (up - readAt < EVERY_MS) return;
        readAt = up;
        Context app = context.getApplicationContext();
        new Thread(() -> {
            try (Cursor c = app.getContentResolver().query(NOW, null, null, null, null)) {
                int i = c == null ? -1 : c.getColumnIndex("code");
                if (i >= 0 && c.moveToFirst()) code = c.getInt(i);
            } catch (RuntimeException e) {
                // Not installed, not shared or not ready: the scene goes on without it.
            }
        }, "weather").start();
    }
}
