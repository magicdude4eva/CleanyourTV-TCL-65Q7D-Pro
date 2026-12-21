import android.graphics.Bitmap;
import android.graphics.Canvas;

import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.time.ZoneId;

/** Render <assets> <package> then groups of <local time> <seconds> <file>. FIELD=value in the environment SCENE_SET sets a field first. */
public class Render {
    public static void main(String[] a) throws Exception {
        Class<?> scene = null;
        for (String n : new String[] {"NightTrainScene", "OrreryScene", "MarbleClockScene", "CuckooClockScene"}) {
            try { scene = Class.forName(a[1] + "." + n); } catch (ClassNotFoundException e) { /* another add-on's */ }
        }
        System.setProperty("preview.assets", a[0]);
        Constructor<?> k = scene.getDeclaredConstructors()[0];
        k.setAccessible(true);
        Object s = k.newInstance((Object) null);
        String set = System.getenv("SCENE_SET");
        if (set != null) for (String kv : set.split(",")) {
            Field f = scene.getDeclaredField(kv.split("=")[0]);
            f.setAccessible(true);
            f.set(s, Integer.valueOf(kv.split("=")[1]));
        }
        Method draw = scene.getDeclaredMethod("draw", Canvas.class, long.class, float.class);
        draw.setAccessible(true);
        for (int i = 2; i + 2 < a.length; i += 3) {
            long now = LocalDateTime.parse(a[i]).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            Bitmap b = Bitmap.createBitmap(1920, 1080, Bitmap.Config.ARGB_8888);
            Canvas c = new Canvas(b);
            c.drawColor(0xFF000000);
            long t0 = System.nanoTime();
            draw.invoke(s, c, now, Float.parseFloat(a[i + 1]));
            System.out.printf("%s %.0f ms%n", a[i + 2], (System.nanoTime() - t0) / 1e6);
            java.awt.image.BufferedImage o = new java.awt.image.BufferedImage(1920, 1080, 1);
            o.createGraphics().drawImage(b.img, 0, 0, null);
            javax.imageio.ImageIO.write(o, "png", new File(a[i + 2]));
        }
    }
}
