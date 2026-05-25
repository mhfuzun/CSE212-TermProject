package com.PortakalMini.Components.Canvas;

public class CanvasGridLayout {
    private int rows;
    private int cols;
    private double padding;

    public CanvasGridLayout(int rows, int cols, double padding) {
        this.rows = rows;
        this.cols = cols;
        this.padding = padding;
    }

    public int getRows() {
        return rows;
    }

    public void setRows(int rows) {
        this.rows = rows;
    }

    public int getCols() {
        return cols;
    }

    public void setCols(int cols) {
        this.cols = cols;
    }

    public double getPadding() {
        return padding;
    }

    public void setPadding(double padding) {
        this.padding = padding;
    }
}
