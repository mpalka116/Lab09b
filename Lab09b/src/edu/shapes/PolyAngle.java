package edu.shapes;
import java.awt.*;

// kątownik (L), punkt bazowy: lewy dolny róg
public class PolyAngle extends AbstractPoly {
    protected int A; // szerokość
    protected int B; // wysokość
    protected int G; // grubość

    public PolyAngle(int x0, int y0, Color f, Color b, int a, int b1, int g) {
        super(x0, y0, f, b, 6);
        this.A = a;
        this.B = b1;
        this.G = g;
    }

    @Override
    protected void updateCoordinates() {
        px[0] = X0;     py[0] = Y0;
        px[1] = X0 + A; py[1] = Y0;
        px[2] = X0 + A; py[2] = Y0 - G;
        px[3] = X0 + G; py[3] = Y0 - G;
        px[4] = X0 + G; py[4] = Y0 - B;
        px[5] = X0;     py[5] = Y0 - B;
    }
}
