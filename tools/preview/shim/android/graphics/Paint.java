package android.graphics;
public class Paint {
    public static final int ANTI_ALIAS_FLAG = 1, FILTER_BITMAP_FLAG = 2, DITHER_FLAG = 4;
    public enum Style { FILL, STROKE, FILL_AND_STROKE }
    public enum Cap { BUTT, ROUND, SQUARE }
    public enum Join { MITER, ROUND, BEVEL }
    public enum Align { LEFT, CENTER, RIGHT }
    int color = 0xFF000000; Style style = Style.FILL; float width = 1, size = 12, spacing; Cap cap = Cap.BUTT; Join join = Join.MITER;
    Shader shader; Align align = Align.LEFT; Typeface face = Typeface.create("sans-serif", 0);
    public Paint() { } public Paint(int f) { }
    public void setColor(int c) { color = c; } public int getColor() { return color; }
    public void setAlpha(int a) { color = color & 0xFFFFFF | a << 24; }
    public void setStyle(Style s) { style = s; } public void setStrokeWidth(float w) { width = w; }
    public void setStrokeCap(Cap c) { cap = c; } public void setStrokeJoin(Join j) { join = j; }
    public Shader setShader(Shader s) { return shader = s; }
    public void setTextSize(float s) { size = s; } public Typeface setTypeface(Typeface t) { return face = t; }
    public void setTextAlign(Align a) { align = a; } public void setLetterSpacing(float s) { spacing = s; }
    public void setAntiAlias(boolean a) { } public void setFilterBitmap(boolean b) { }
    java.awt.font.TextLayout layout(String s) {
        java.util.Map<java.awt.font.TextAttribute, Object> m = new java.util.HashMap<>();
        m.put(java.awt.font.TextAttribute.TRACKING, spacing);
        return new java.awt.font.TextLayout(s, face.font.deriveFont(size).deriveFont(m), new java.awt.font.FontRenderContext(null, true, true));
    }
    public float measureText(String s) { return s.isEmpty() ? 0 : layout(s).getAdvance(); }
}
