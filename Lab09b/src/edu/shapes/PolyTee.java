package edu.shapes;
import java.awt.*;

// teownik (T), punkt bazowy: lewy górny róg
public class PolyTee extends AbstractPoly {
    protected int A; // szerokość
    protected int H; // wysokość
    protected int G; // grubość

    public PolyTee(int x0, int y0, Color f, Color b, int a, int h, int g) {
        super(x0, y0, f, b, 8);
        this.A = a;
        this.H = h;
        this.G = g;
    }

    @Override
    protected void updateCoordinates() {
        int s = (A - G) / 2; // odległość środnika od lewej krawędzi
        px[0] = X0;         py[0] = Y0;
        px[1] = X0 + A;     py[1] = Y0;
        px[2] = X0 + A;     py[2] = Y0 + G;
        px[3] = X0 + s + G; py[3] = Y0 + G;
        px[4] = X0 + s + G; py[4] = Y0 + H;
        px[5] = X0 + s;     py[5] = Y0 + H;
        px[6] = X0 + s;     py[6] = Y0 + G;
        px[7] = X0;         py[7] = Y0 + G;
    }
}
