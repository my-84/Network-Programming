package enshu11;

import javax.swing.*;
import java.awt.*;

public class Paint4 extends JFrame {
    JButton clearBtn;
    JButton endBtn;
    JButton undoBtn;    // ☆５
    JButton redoBtn;    // ６
    ButtonGroup bg;
    JRadioButton r1, r2, r3, r4, r5, r6, r7;    // △３, △４, ☆１０
    /* <========= ☆１ ========== */
    ButtonGroup colorbg;
    JToggleButton c1, c2, c3, c4, c5, c6, c7;
    /* ========== ☆１ =========> */

    public static void main(String[] args) {
        Paint4 p = new Paint4();
        PaintCanvas canvas;
        String fname = null;

        if(args.length == 1) fname = args[0];
        p.setTitle("Paint4");
        // canvas
        canvas = new PaintCanvas(p, fname);
        canvas.setBackground(Color.WHITE);

        JToolBar toolBar = new JToolBar(JToolBar.VERTICAL);
        toolBar.setFloatable(false);
        toolBar.setBackground(Color.LIGHT_GRAY);    // ☆１

        p.r1 = new JRadioButton("丸",true);
        p.r2 = new JRadioButton("円");
        p.r3 = new JRadioButton("楕円");    // △３
        p.r4 = new JRadioButton("四角");
        p.r5 = new JRadioButton("線");
        p.r6 = new JRadioButton("折れ線");    // △４
        p.r7 = new JRadioButton("フリーハンド");   // ☆１０
        p.bg = new ButtonGroup();
        p.bg.add(p.r1);
        p.bg.add(p.r2);
        p.bg.add(p.r3);     // △３
        p.bg.add(p.r4);
        p.bg.add(p.r5);
        p.bg.add(p.r6);     // △４
        p.bg.add(p.r7);     // ☆１０

        /* <========= ☆１ ========== */
        p.c1 = new JToggleButton("",true); // 赤
        p.c1.setBackground(new Color(0xff8989));
        p.c2 = new JToggleButton(""); // ピンク
        p.c2.setBackground(new Color(0xff89ff));
        p.c3 = new JToggleButton(""); // 青
        p.c3.setBackground(new Color(0x8989ff));
        p.c4 = new JToggleButton(""); // 水
        p.c4.setBackground(new Color(0x89ffff));
        p.c5 = new JToggleButton(""); // 緑
        p.c5.setBackground(new Color(0x89ff89));
        p.c6 = new JToggleButton(""); // 橙
        p.c6.setBackground(new Color(0xffc489));
        p.c7 = new JToggleButton(""); // 黒
        p.c7.setBackground(Color.black);
        p.colorbg = new ButtonGroup();
        p.colorbg.add(p.c1);
        p.colorbg.add(p.c2);
        p.colorbg.add(p.c3);
        p.colorbg.add(p.c4);
        p.colorbg.add(p.c5);
        p.colorbg.add(p.c6);
        p.colorbg.add(p.c7);

        p.c1.addActionListener(canvas);
        p.c2.addActionListener(canvas);
        p.c3.addActionListener(canvas);
        p.c4.addActionListener(canvas);
        p.c5.addActionListener(canvas);
        p.c6.addActionListener(canvas);
        p.c7.addActionListener(canvas);
        /* ========== ☆１ =========> */

        p.clearBtn = new JButton("消去");
        p.endBtn = new JButton("終了");
        p.undoBtn = new JButton("Undo");    // ☆５
        p.redoBtn = new JButton("Redo");    // ６

        p.clearBtn.addActionListener(canvas);
        p.endBtn.addActionListener(canvas);
        p.undoBtn.addActionListener(canvas);    // ☆５
        p.redoBtn.addActionListener(canvas);    // ６

        toolBar.add(p.r1);
        toolBar.add(p.r2);
        toolBar.add(p.r3);      // △３
        toolBar.add(p.r4);
        toolBar.add(p.r5);
        toolBar.add(p.r6);      // △４
        toolBar.add(p.r7);      // ☆１０
        /* <========= ☆１ ========== */
        toolBar.addSeparator(new Dimension(0,40));   // 軽微な見た目の調整

        toolBar.add(p.c1);
        p.c1.setMaximumSize(new Dimension(20, 20));
        p.c1.setMinimumSize(new Dimension(20, 20));
        p.c1.setPreferredSize(new Dimension(20, 20));
        p.c1.setBorder(BorderFactory.createLineBorder(Color.white, 2));
        p.c1.setContentAreaFilled(false);
        p.c1.setOpaque(true);

        toolBar.add(p.c2);
        p.c2.setMaximumSize(new Dimension(20, 20));
        p.c2.setMinimumSize(new Dimension(20, 20));
        p.c2.setPreferredSize(new Dimension(20, 20));
        p.c2.setBorder(BorderFactory.createLineBorder(Color.lightGray, 2));
        p.c2.setContentAreaFilled(false);
        p.c2.setOpaque(true);

        toolBar.add(p.c3);
        p.c3.setMaximumSize(new Dimension(20, 20));
        p.c3.setMinimumSize(new Dimension(20, 20));
        p.c3.setPreferredSize(new Dimension(20, 20));
        p.c3.setBorder(BorderFactory.createLineBorder(Color.lightGray, 2));
        p.c3.setContentAreaFilled(false);
        p.c3.setOpaque(true);

        toolBar.add(p.c4);
        p.c4.setMaximumSize(new Dimension(20, 20));
        p.c4.setMinimumSize(new Dimension(20, 20));
        p.c4.setPreferredSize(new Dimension(20, 20));
        p.c4.setBorder(BorderFactory.createLineBorder(Color.lightGray, 2));
        p.c4.setContentAreaFilled(false);
        p.c4.setOpaque(true);

        toolBar.add(p.c5);
        p.c5.setMaximumSize(new Dimension(20, 20));
        p.c5.setMinimumSize(new Dimension(20, 20));
        p.c5.setPreferredSize(new Dimension(20, 20));
        p.c5.setBorder(BorderFactory.createLineBorder(Color.lightGray, 2));
        p.c5.setContentAreaFilled(false);
        p.c5.setOpaque(true);

        toolBar.add(p.c6);
        p.c6.setMaximumSize(new Dimension(20, 20));
        p.c6.setMinimumSize(new Dimension(20, 20));
        p.c6.setPreferredSize(new Dimension(20, 20));
        p.c6.setBorder(BorderFactory.createLineBorder(Color.lightGray, 2));
        p.c6.setContentAreaFilled(false);
        p.c6.setOpaque(true);

        toolBar.add(p.c7);
        p.c7.setMaximumSize(new Dimension(20, 20));
        p.c7.setMinimumSize(new Dimension(20, 20));
        p.c7.setPreferredSize(new Dimension(20, 20));
        p.c7.setBorder(BorderFactory.createLineBorder(Color.lightGray, 2));
        p.c7.setContentAreaFilled(false);
        p.c7.setOpaque(true);

        toolBar.addSeparator(new Dimension(0,40));   // 軽微な見た目の調整
        /* ========== ☆１ =========> */

        toolBar.add(p.undoBtn);     // ☆５
        toolBar.add(p.redoBtn);     // ６
        toolBar.addSeparator(new Dimension(0,15));   // 軽微な見た目の調整
        toolBar.add(p.clearBtn);                                   // 軽微な見た目の調整
        toolBar.addSeparator(new Dimension(0,15));   // 軽微な見た目の調整
        toolBar.add(p.endBtn);                                     // 軽微な見た目の調整

        p.getContentPane().add(toolBar, BorderLayout.EAST);
        p.getContentPane().add(canvas, BorderLayout.CENTER);
        p.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        p.setSize(900, 600);
        p.setLocationRelativeTo(null);
        p.setVisible(true);
    }
}