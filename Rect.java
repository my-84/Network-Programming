package enshu11;

import java.awt.*;
import java.awt.geom.*;

public class Rect extends Figure{
    Rectangle2D f;

    @Override public void paint(Graphics2D g){ // 描画のための処理
        /* <========= ☆２ ========== */
        // 仕様変更
        f = new Rectangle2D.Double(Math.min(x, x + w), Math.min(y, y + h), Math.abs(w), Math.abs(h));
        /* ========== ☆２ =========> */
        g.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setPaint(color);
        g.draw(f);    //g.fill(f);
    }
}