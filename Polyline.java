// △４
package enshu11;

import java.util.*;
import java.awt.*;
import java.awt.geom.*;

public class Polyline extends Figure {
    
    ArrayList<Point2D.Double> points;
    Point2D.Double preP;

    Polyline() {
        points = new ArrayList<Point2D.Double>();
    }

    @Override public void addPoint(Point2D.Double p) {
        points.add(p);
    }

    @Override public void preview(Point2D.Double p) {
        this.preP = p;
    }

    @Override public void paint(Graphics2D g){ // 描画のための処理
        g.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setPaint(color);
        for (int i = 0; i < points.size() - 1; i++) {
            Point2D.Double p1 = points.get(i);
            Point2D.Double p2 = points.get(i + 1);
            g.draw(new Line2D.Double(p1, p2));
        }
        if (preP != null && !points.isEmpty()) {
            Point2D.Double lsP = points.get(points.size() - 1);
            g.draw(new Line2D.Double(lsP, preP));
        }
    }
}