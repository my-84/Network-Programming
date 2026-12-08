package enshu11;

import java.awt.*;
import java.awt.geom.*;

public class Rect extends Figure{
    Rectangle2D f;

    @Override public void paint(Graphics2D g){ // 描画のための処理
        // f = new Rectangle2D.Double(Math.min(x, x + w), Math.min(y, y + h), Math.abs(w), Math.abs(h));
        /* ========== ☆２ ========== */
        f = new Rectangle2D.Double(x - Math.abs(w), y - Math.abs(h), Math.abs(w) * 2, Math.abs(h) * 2);
        /* ========== ☆２ ========== */
        g.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setPaint(color);
        g.draw(f);    //g.fill(f);
    }
}