package android.graphics;
public class RadialGradient extends Shader {
    private final java.awt.Paint p;
    public RadialGradient(float x, float y, float r, int a, int b, TileMode m) { this(x, y, r, new int[] {a, b}, null, m); }
    public RadialGradient(float x, float y, float r, int[] c, float[] s, TileMode m) {
        p = new java.awt.RadialGradientPaint(x, y, r, stops(s, c.length), colours(c));
    }
    java.awt.Paint awt() { return p; }
}
