package android.graphics;
import java.awt.Paint;
public abstract class Shader {
    public enum TileMode { CLAMP, REPEAT, MIRROR }
    abstract Paint awt();
    static java.awt.Color[] colours(int[] c) {
        java.awt.Color[] r = new java.awt.Color[c.length];
        for (int i = 0; i < c.length; i++) r[i] = new java.awt.Color(c[i], true);
        return r;
    }
    static float[] stops(float[] p, int n) {
        float[] r = new float[n];
        for (int i = 0; i < n; i++) r[i] = p == null ? i / (n - 1f) : p[i];
        for (int i = 1; i < n; i++) if (r[i] <= r[i - 1]) r[i] = Math.nextUp(r[i - 1]);
        return r;
    }
}
