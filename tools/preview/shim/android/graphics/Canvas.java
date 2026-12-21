package android.graphics;
import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.util.ArrayDeque;
public class Canvas {
    private Graphics2D g; private final ArrayDeque<Graphics2D> stack = new ArrayDeque<>(); private final int w, h;
    public Canvas() { this(Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888)); }
    public Canvas(Bitmap b) {
        g = b.img.createGraphics(); w = b.getWidth(); h = b.getHeight();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
    }
    public int save() { stack.push(g); g = (Graphics2D) g.create(); return stack.size(); }
    public void restore() { g = stack.pop(); }
    public void translate(float x, float y) { g.translate(x, y); } public void scale(float x, float y) { g.scale(x, y); }
    public void rotate(float d) { g.rotate(Math.toRadians(d)); } public void rotate(float d, float x, float y) { g.rotate(Math.toRadians(d), x, y); }
    public boolean clipRect(float l, float t, float r, float b) { g.clip(new Rectangle2D.Float(l, t, r - l, b - t)); return true; }
    public boolean clipPath(Path p) { g.clip(p.p); return true; }
    public void drawColor(int c) { Graphics2D q = (Graphics2D) g.create(); q.setTransform(new AffineTransform()); q.setColor(new java.awt.Color(c, true)); q.fillRect(0, 0, w, h); q.dispose(); }
    private void shape(Shape s, Paint p) {
        Composite was = g.getComposite();
        if (p.shader != null) { g.setPaint(p.shader.awt()); g.setComposite(AlphaComposite.SrcOver.derive((p.color >>> 24) / 255f)); }
        else g.setColor(new java.awt.Color(p.color, true));
        if (p.style != Paint.Style.STROKE) g.fill(s);
        else { g.setStroke(new BasicStroke(p.width, p.cap == Paint.Cap.ROUND ? 1 : p.cap == Paint.Cap.BUTT ? 0 : 2, p.join == Paint.Join.ROUND ? 1 : 0)); g.draw(s); }
        g.setComposite(was);
    }
    public void drawRect(float l, float t, float r, float b, Paint p) { shape(new Rectangle2D.Float(l, t, r - l, b - t), p); }
    public void drawRoundRect(float l, float t, float r, float b, float x, float y, Paint p) { shape(new RoundRectangle2D.Float(l, t, r - l, b - t, 2 * x, 2 * y), p); }
    public void drawCircle(float x, float y, float r, Paint p) { shape(new Ellipse2D.Float(x - r, y - r, 2 * r, 2 * r), p); }
    public void drawOval(float l, float t, float r, float b, Paint p) { shape(new Ellipse2D.Float(l, t, r - l, b - t), p); }
    public void drawLine(float a, float b, float c, float d, Paint p) { Paint.Style s = p.style; p.style = Paint.Style.STROKE; shape(new Line2D.Float(a, b, c, d), p); p.style = s; }
    public void drawArc(float l, float t, float r, float b, float a, float s, boolean centre, Paint p) { shape(new Arc2D.Float(l, t, r - l, b - t, -a, -s, centre ? Arc2D.PIE : Arc2D.OPEN), p); }
    public void drawPath(Path path, Paint p) { shape(path.p, p); }
    public void drawText(String s, float x, float y, Paint p) {
        if (s.isEmpty()) return;
        java.awt.font.TextLayout t = p.layout(s);
        float a = p.align == Paint.Align.LEFT ? 0 : p.align == Paint.Align.CENTER ? t.getAdvance() / 2 : t.getAdvance();
        shape(t.getOutline(AffineTransform.getTranslateInstance(x - a, y)), p);
    }
    public void drawBitmap(Bitmap b, Rect src, RectF d, Paint p) {
        BufferedImage i = b.img;
        if (b.config == Bitmap.Config.ALPHA_8) {
            i = new BufferedImage(b.getWidth(), b.getHeight(), BufferedImage.TYPE_INT_ARGB);
            int[] v = b.img.getRGB(0, 0, i.getWidth(), i.getHeight(), null, 0, i.getWidth());
            for (int k = 0; k < v.length; k++) v[k] = (v[k] >>> 24) * (p.color >>> 24) / 255 << 24 | p.color & 0xFFFFFF;
            i.setRGB(0, 0, i.getWidth(), i.getHeight(), v, 0, i.getWidth());
        }
        AffineTransform m = AffineTransform.getTranslateInstance(d.left, d.top);
        m.scale((d.right - d.left) / i.getWidth(), (d.bottom - d.top) / i.getHeight());
        g.drawImage(i, m, null);
    }
}
