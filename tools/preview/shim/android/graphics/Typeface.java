package android.graphics;
import java.awt.Font;
public class Typeface {
    public static final int NORMAL = 0, BOLD = 1;
    final Font font;
    private Typeface(Font f) { font = f; }
    public static Typeface create(String name, int style) {
        String f = name.startsWith("serif") ? "Serif" : name.contains("mono") ? "Monospaced" : "SansSerif";
        return new Typeface(new Font(f, style == BOLD || name.contains("medium") || name.contains("black") ? Font.BOLD : Font.PLAIN, 10));
    }
}
