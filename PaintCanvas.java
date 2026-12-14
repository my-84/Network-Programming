package enshu11;

import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.io.*;

// 描画キャンバス
public class PaintCanvas extends JPanel implements MouseListener, MouseMotionListener, ActionListener {
    Figure obj = null;
    double x, y;
    Paint4 p4;
    ArrayList<Figure> objList;   // 描画する全オブジェクトを管理する
    ArrayList<Figure> undoList;  // ☆５
    ArrayList<Figure> backup;    // ６
    int mode = 0;

    PaintCanvas(Paint4 p, String fname) {
        this.p4 = p;
        objList = new ArrayList<Figure>();
        undoList = new ArrayList<Figure>();   // ☆５
        backup = null;                        // ６
        addMouseListener(this);
        addMouseMotionListener(this);
        if(fname != null) load(fname);
    }

    @Override public void mousePressed(MouseEvent e) {
        Point2D p = e.getPoint();

        x = p.getX();
        y = p.getY();

        /* <========= △４ ========== */
        // 折れ線作成中のとき
        if (mode == 4) {
        if (SwingUtilities.isRightMouseButton(e)) {   // 右クリックで終了
            obj.preview(null);
            objList.add(obj);
            undoList.clear();
            backup = null;
            obj = null;
            mode = 0;
        } else {
            obj.addPoint(new Point2D.Double(x, y));
        }
        repaint();
        return;
        }

        if (SwingUtilities.isRightMouseButton(e)) return;   // 作成中でない右クリックは無視
        /* ========== △４ =========> */

        // 図形セレクタ
        if(p4.r1.isSelected()){  // 丸
            mode = 1;
            obj = new Dot();
        } else if(p4.r2.isSelected()){  // 円
            mode = 2;
            obj = new Circle();
        /* <========= △３ ========== */
        } else if(p4.r3.isSelected()){  // 楕円
            mode = 2;
            obj = new Ellipse();
        /* ========== △３ =========> */
        } else if(p4.r4.isSelected()){  // 四角
            mode = 2;
            obj = new Rect();
        } else if(p4.r5.isSelected()){  // 線
            mode = 2;
            obj = new Line();
        /* <========= △４ ========== */
        } else if(p4.r6.isSelected()){  // 折れ線
            mode = 4;
            obj = new Polyline();
            obj.addPoint(new Point2D.Double(x, y));
        /* ========== △４ =========> */
        /* <========= ☆１０ ========== */
        } else if(p4.r7.isSelected()){  // フリーハンド
            mode = 3;
            obj = new Freehand();
            obj.addPoint(new Point2D.Double(x, y));
        }
        /* ========== ☆１０ =========> */
        /* <========= ☆１ ========== */
        // 色セレクタ
        if(p4.c1.isSelected()){
            obj.color = new Color(0xff8989);
        } else if(p4.c2.isSelected()){
            obj.color = new Color(0xff89ff);
        } else if(p4.c3.isSelected()){
            obj.color = new Color(0x8989ff);
        } else if(p4.c4.isSelected()){
            obj.color = new Color(0x89ffff);
        } else if(p4.c5.isSelected()){
            obj.color = new Color(0x89ff89);
        } else if(p4.c6.isSelected()){
            obj.color = new Color(0xffc489);
        } else if(p4.c7.isSelected()){
            obj.color = Color.black;
        }
        /* ========== ☆１ =========> */
        if(obj != null){
            obj.moveto(x,y);
        }
        repaint();
    }

    @Override public void mouseDragged(MouseEvent e) {
        Point2D p = e.getPoint();

        x = p.getX();
        y = p.getY();
        if(mode == 1){
            obj.moveto(x, y);
        } else if(mode == 2){
            obj.setWH(x - obj.x, y - obj.y);   // 幅と高さの設定
        /* <========= ☆１０ ========== */
        } else if(mode == 3){
            obj.addPoint(new Point2D.Double(x, y));
        }
        /* ========== ☆１０ =========> */
        repaint();
    }

    @Override public void mouseReleased(MouseEvent e) {
        if (mode == 4) return;  // 折れ線作成中は無効化（△４）
        Point2D p = e.getPoint();

        x = p.getX();
        y = p.getY();
        if(mode == 1) obj.moveto(x, y);
        else if(mode == 2) obj.setWH(x - obj.x, y - obj.y);
        else if(mode == 3) obj.addPoint(new Point2D.Double(x, y));   // ☆１０
        if(mode >= 1){
            objList.add(obj);
            undoList.clear();   // ☆５
            backup = null;      // ６
            obj = null;
        }
        mode = 0;
        repaint();
    }

    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    @Override public void mouseClicked(MouseEvent e) {}
    @Override public void mouseMoved(MouseEvent e) {
        /* <========= △４ ========== */
        if (mode == 4) {
            obj.preview(new Point2D.Double(e.getX(), e.getY()));
            repaint();
        }
        /* ========== △４ =========> */
    }

    @Override public void actionPerformed(ActionEvent e){  //ボタン
        if(e.getSource() == p4.endBtn) {   // 終了ボタン
            save("paint.dat");
            System.exit(0);
        } else if(e.getSource() == p4.clearBtn) {   // クリアボタン
            if(mode == 4) return;     // 折れ線作成中は無効化（△４）
            /* <========= ６ ========== */
            backup = new ArrayList<Figure>();
            backup.addAll(objList);
            /* ========== ６ =========> */
            objList.clear();
            undoList.clear();   // ☆５
            repaint();
        /* <========= ☆５ ========== */
        } else if(e.getSource() == p4.undoBtn) {    // undoボタン（☆５）
            if(mode == 4) return;     // 折れ線作成中は無効化（△４）
            /* <========= ６ ========== */
            if(backup != null) {
                objList.addAll(backup);
                backup = null;
                repaint();
            /* ========== ６ =========> */
            } else if(!objList.isEmpty()) {
                undoList.add(objList.get(objList.size() - 1));
                objList.remove(objList.size() - 1);
                repaint();
            }
        /* ========== ☆５ =========> */
        /* <========= ６ ========== */
        } else if(e.getSource() == p4.redoBtn) {    // redoボタン（６）
            if(mode == 4) return;     // 折れ線作成中は無効化（△４）
            if(!undoList.isEmpty()) {
                objList.add(undoList.get(undoList.size() - 1));
                undoList.remove(undoList.size() - 1);
                repaint();
            }
        }
        /* ========== ６ =========> */
        /* <========= ☆１ ========== */
        JToggleButton[] all = { p4.c1, p4.c2, p4.c3, p4.c4, p4.c5, p4.c6, p4.c7 };
        for(int i = 0; i < all.length; i++){
            if(all[i].isSelected()){
                all[i].setBorder(BorderFactory.createLineBorder(Color.white, 2));
            } else {
                all[i].setBorder(BorderFactory.createLineBorder(Color.lightGray, 2));
            }
        }
        /* ========== ☆１ =========> */
    }

    @Override protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        Figure f;
        for(int i = 0; i < objList.size(); i++){//objList のすべての要素について
            f = objList.get(i); // i 番目の要素取得.
            f.paint(g2);        // その要素の paint メソッド呼出し
        }
        if(obj != null && mode > 1) obj.paint(g2); // 現在作成中の要素も描画
    }
    public void save(String fname){
        try {
            FileOutputStream fos = new FileOutputStream(fname);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(objList);
            oos.close();
            fos.close();
        } catch(IOException e){ e.printStackTrace();
        }
    }
    @SuppressWarnings("unchecked")
    public void load(String fname){
        try {
            FileInputStream fis = new FileInputStream(fname);
            ObjectInputStream ois = new ObjectInputStream(fis);
            objList = (ArrayList<Figure>)ois.readObject();
            ois.close();
            fis.close();
        } catch(IOException e){ e.printStackTrace();
        } catch(ClassNotFoundException e){ e.printStackTrace();
        }
        repaint(); // 再描画
    }
}