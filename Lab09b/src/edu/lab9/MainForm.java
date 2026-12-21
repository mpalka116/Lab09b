package edu.lab9;

import edu.libpanel.PaintPanel;
import edu.shapes.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainForm extends JFrame {
    private JPanel mainPanel;
    private JPanel graphicArea;
    Document document;

    public MainForm(String title) {
        super(title);
        this.setContentPane(mainPanel);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        document = new Document((PaintPanel) graphicArea);

        // koła z laboratorium 9a
        document.addShape(new ShapeCircle(150, 170, Color.lightGray, Color.RED, 70));
        document.addShape(new ShapeCircle(620, 200, Color.YELLOW, Color.BLUE, 90));

        // trójkąty prostokątne
        document.addShape(new PolyRTriangle(320, 260, Color.yellow, Color.BLUE, 170, 125));
        document.addShape(new PolyRTriangle(780, 290, Color.gray, Color.BLACK, 90, 220));

        // zadanie 1: kątowniki, ceowniki, teowniki
        document.addShape(new PolyAngle(80, 540, Color.CYAN, Color.BLACK, 120, 160, 30));
        document.addShape(new PolyAngle(240, 540, Color.ORANGE, Color.BLACK, 160, 100, 25));
        document.addShape(new PolyChannel(460, 540, Color.GREEN, Color.BLACK, 100, 180, 25));
        document.addShape(new PolyChannel(610, 540, Color.PINK, Color.BLACK, 140, 120, 30));
        document.addShape(new PolyTee(810, 370, Color.MAGENTA, Color.BLACK, 140, 170, 30));
        document.addShape(new PolyTee(1000, 400, Color.LIGHT_GRAY, Color.BLUE, 180, 130, 40));

        // zadanie 2: napisy
        document.addShape(new ShapeText(950, 150, "Kształtowniki",
                new Font("Serif", Font.BOLD, 40), Color.RED));
        document.addShape(new ShapeText(80, 680, "Programowanie Java, lab 09b",
                new Font("SansSerif", Font.PLAIN, 32), Color.BLUE));

        document.redraw();

        graphicArea.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) { graphicAreaMousePressed(e); }
            @Override
            public void mouseReleased(MouseEvent e) { graphicAreaMouseReleased(); }
        });
        graphicArea.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) { graphicAreaMouseDragged(e); }
        });
    }

    private void graphicAreaMousePressed(MouseEvent evt) {
        if (evt.getButton() == MouseEvent.BUTTON1) {
            if (document.selectShape(evt.getX(), evt.getY()))
                document.redraw();
        }
    }

    private void graphicAreaMouseReleased() {
        document.deselectShape();
        document.redraw();
    }

    private void graphicAreaMouseDragged(MouseEvent evt) {
        document.moveSelectedTo(evt.getX(), evt.getY());
        long time = document.redraw();
        if (time > 0)
            setTitle(String.format("Kształtowniki, czas rysowania %d ms", time));
    }

    private void createUIComponents() {
        graphicArea = new PaintPanel();
    }
}