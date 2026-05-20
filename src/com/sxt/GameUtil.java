package com.sxt;

import java.awt.*;

//静态类，工具，方法
public class GameUtil {

    //地雷的个数
    static int RAY_MAX = 100;
    //地图宽(格子数量)
    static int MAP_W = 36;
    //地图高
    static int MAP_H = 18;
    //雷区偏移量
    static int OFFSET = 45;
    //格子边长
    static int SQUARE_LENGTH = 50;

    //插旗数量
    static int FLAG_NUM = 0;

    //鼠标相关
    //坐标
    static int MOUSE_X;
    static int MOUSE_Y;
    //状态
    static boolean LEFT = false;
    static boolean RIGHT = false;

    //到计时
    static long START_TIME;
    static long END_TIME;

    //游戏状态 0游戏中 1胜利 2失败 3难度选择
    static int state = 3;
    //游戏难度
    static int level;

    //底层元素 -1是雷 0为空 1~8是数字
    static int[][] DATA_BOTTOM = new int[MAP_W + 2][MAP_H + 2];

    //载入图片
    static Image lei = Toolkit.getDefaultToolkit().getImage(GameUtil.class.getResource("/image/boom.gif"));
    //数字图片
    static Image[] images = new Image[9];
    static {
        for (int i = 0; i <= 8; i++) {
            images[i] = Toolkit.getDefaultToolkit().getImage(GameUtil.class.getResource("/image/" + i + ".gif"));
        }
    }

    //顶层元素 -1是无覆盖， 0覆盖 1插旗 2插错旗
    static int[][] DATA_TOP = new int[MAP_W + 2][MAP_H + 2];
    //载入图片
    static Image top = Toolkit.getDefaultToolkit().getImage(GameUtil.class.getResource("/image/unknow.gif"));
    static Image flag = Toolkit.getDefaultToolkit().getImage(GameUtil.class.getResource("/image/flag.gif"));
    static Image noflag = Toolkit.getDefaultToolkit().getImage(GameUtil.class.getResource("/image/12.gif"));


    static Image face = Toolkit.getDefaultToolkit().getImage(GameUtil.class.getResource("/image/12.gif"));
    static Image win = Toolkit.getDefaultToolkit().getImage(GameUtil.class.getResource("/image/flag.gif"));
    static Image over = Toolkit.getDefaultToolkit().getImage(GameUtil.class.getResource("/image/13.gif"));



    static void drawWord(Graphics g, String str, int x, int y, int size, Color color) {
        g.setColor(color);
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, size));
        g.drawString(str, x, y);
    }
}
