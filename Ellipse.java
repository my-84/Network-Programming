package enshu11;

import java.awt.*;
import java.awt.geom.*;

public class Ellipse extends Figure{
    Ellipse2D f;

    @Override public void paint(Graphics2D g){ // 描画のための処理
        /* <========= △３ ========== */
        // 仕様変更
        f = new Ellipse2D.Double(Math.min(x, x + w), Math.min(y, y + h), Math.abs(w), Math.abs(h));
        /* ========== △３ =========> */
        // f = new Ellipse2D.Double(x - Math.abs(w), y - Math.abs(h), Math.abs(w) * 2, Math.abs(h) * 2);
        g.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setPaint(color);
        g.draw(f);    //g.fill(f);
    }
}