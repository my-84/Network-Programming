package enshu11;

import java.awt.*;
import java.awt.geom.*;   // ☆１０

public class Figure extends Coord {
    Color color;
    double w, h;
    Figure(){
        color = Color.BLACK;
    }
    public void paint(Graphics2D g){} // 描画処理用 (ただしここでは描画しない)
    public void setWH(double w, double h){
        this.w = w;
        this.h = h;
    }
    public void preview(Point2D.Double p){} // Polyline用（なにもしない）　△４
    public void addPoint(Point2D.Double p){} // Freehand用（なにもしない）　☆１０
}