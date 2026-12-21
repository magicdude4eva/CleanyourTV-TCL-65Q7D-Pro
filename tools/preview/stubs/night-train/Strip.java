package io.github.magicdude4eva.nighttrain;
import android.graphics.Canvas;
/** Stands in for the add-on's Strip, which needs the TV's graphics chip. */
final class Strip {
    interface Drawing { void on(Canvas c); }
    void draw(Canvas c, long look, float left, float right, Drawing drawing) { drawing.on(c); }
}
