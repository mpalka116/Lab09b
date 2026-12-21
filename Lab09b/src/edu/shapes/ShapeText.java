package edu.shapes;
import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.geom.Rectangle2D;

// napis, punkt bazowy: lewy koniec linii bazowej tekstu
public class ShapeText implements IShape {
    private int x0;
    private int y0;
    private int offsetX;
    private int offsetY;
    private final String text;
    private final Font font;
    private final Color color;

    public ShapeText(int x0, int y0, String text, Font font, Color color) {
        this.x0 = x0;
        this.y0 = y0;
        this.text = text;
        this.font = font;
        this.color = color;
    }

    // prostokąt ograniczający tekst, przesunięty do punktu (x0, y0)
    private Rectangle2D getBounds() {
        FontRenderContext frc = new FontRenderContext(null, true, false);
        Rectangle2D r = font.getStringBounds(text, frc);
        return new Rectangle2D.Double(x0 + r.getX(), y0 + r.getY(),
                r.getWidth(), r.getHeight());
    }

    @Override
    public void draw(Graphics graphics, boolean selected) {
        Graphics2D g2d = (Graphics2D) graphics;
        g2d.setFont(font);
        g2d.setColor(color);
        g2d.drawString(text, x0, y0);
        if (selected) {
            g2d.setStroke(new BasicStroke(2));
            g2d.draw(getBounds());
        }
    }

    @Override
    public boolean select(int xk, int yk) {
        if (!getBounds().contains(xk, yk))
            return false;
        offsetX = xk - x0;
        offsetY = yk - y0;
        return true;
    }

    @Override
    public void moveBy(int dx, int dy) {
        x0 += dx;
        y0 += dy;
    }

    @Override
    public void moveTo(int x, int y) {
        x0 = x - offsetX;
        y0 = y - offsetY;
    }
}
