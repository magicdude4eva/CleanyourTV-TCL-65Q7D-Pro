package android.content;
/** The preview has no Android behind it: scenes get null and must cope. This only lets them compile. */
public abstract class Context {
    public interface Assets { java.io.InputStream open(String name) throws java.io.IOException; }
    public abstract Assets getAssets();
}
