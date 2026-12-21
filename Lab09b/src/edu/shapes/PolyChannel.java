package edu.shapes;
import java.awt.*;

// ceownik (C), punkt bazowy: lewy dolny róg
public class PolyChannel extends AbstractPoly {
    protected int A; // szerokość
    protected int H; // wysokość
    protected int G; // grubość

    public PolyChannel(int x0, int y0, Color f, Color b, int a, int h, int g) {
        super(x0, y0, f, b, 8);
        this.A = a;
        this.H = h;
        this.G = g;
    }

    @Override
    protected void updateCoordinates() {
        px[0] = X0;     py[0] = Y0;
        px[1] = X0 + A; py[1] = Y0;
        px[2] = X0 + A; py[2] = Y0 - G;
        px[3] = X0 + G; py[3] = Y0 - G;
        px[4] = X0 + G; py[4] = Y0 - H + G;
        px[5] = X0 + A; py[5] = Y0 - H + G;
        px[6] = X0 + A; py[6] = Y0 - H;
        px[7] = X0;     py[7] = Y0 - H;
    }
}
