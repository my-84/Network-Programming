// △４
// Linesクラスを継承（☆１０）
package enshu11;

import java.awt.*;
import java.awt.geom.*;

public class Polyline extends Lines {
    Point2D.Double preP;

    @Override public void preview(Point2D.Double p) {
        this.preP = p;
    }

    @Override public void paint(Graphics2D g){ // 描画のための処理
        super.paint(g);
        if (preP != null && !points.isEmpty()) {
            Point2D.Double lsP = points.get(points.size() - 1);
            g.draw(new Line2D.Double(lsP, preP));
        }
    }
}