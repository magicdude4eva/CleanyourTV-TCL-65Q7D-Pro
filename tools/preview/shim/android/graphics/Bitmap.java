package android.graphics;
import java.awt.image.BufferedImage;
public class Bitmap {
    public enum Config { ALPHA_8, ARGB_8888 }
    public final BufferedImage img; final Config config;
    private Bitmap(int w, int h, Config c) { img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB); config = c; }
    public static Bitmap createBitmap(int w, int h, Config c) { return new Bitmap(w, h, c); }
    public int getWidth() { return img.getWidth(); } public int getHeight() { return img.getHeight(); }
    public void recycle() { }
}
