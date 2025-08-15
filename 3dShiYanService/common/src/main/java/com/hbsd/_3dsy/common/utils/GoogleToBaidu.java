package com.hbsd._3dsy.common.utils;

import java.io.File;

/**
 * Created by Administrator on 2020/1/10.
 */
public class GoogleToBaidu {
    static int[] baiduX = {0, 0, 1, 3, 6, 12, 24, 49, 98, 197, 395, 790, 1581,
            3163, 6327, 12654, 25308, 50617};
    static int[] baiduY = {0, 0, 0, 1, 2, 4, 9, 18, 36, 73, 147, 294, 589,
            1178, 2356, 4712, 9425, 18851};
    static int[] googleX = {0, 1, 3, 7, 13, 26, 52, 106, 212, 425, 851, 1702,
            3405, 6811, 13623, 27246, 54492, 107917};
    static int[] googleY = {0, 0, 1, 2, 5, 12, 23, 47, 95, 190, 380, 761,
            1522, 3045, 6091, 12183, 24366, 47261};

    /**
     * 转换瓦片
     *
     * @param dir
     * @param zoom
     */
    public void execute(File dir, int zoom) {
        if (dir.isDirectory()) {
            File[] xfs = dir.listFiles();
            for (int i = 0; i < xfs.length; i++) {
                File xf = xfs[i];
                if (xf.isDirectory()) {
                    File[] yfs = xf.listFiles();//Y轴为瓦片文件,先替换文件再替换文件夹
                    for (int j = 0; j < yfs.length; j++) {
                        File yf = yfs[j];
                        String yName = yf.getName();
                        String path = yf.getParent();
                        String fileType = yName.replaceAll("\\d", "");
                        if (yf.isFile()
                                && yName.matches("^\\d+\\.(png|jpg){1}$")) {//只有png和jpg后缀的文件才替换
                            int newY = googleToBaiduY(Integer.valueOf(yName
                                    .replaceAll("\\D", "")), zoom);
                            File yNew = new File(path + File.separator
                                    + newY + fileType);
                            yf.renameTo(yNew);
//                            System.out.println(yName + "to"
//                                    + yNew.getName());
                        }
                    }
                    int nX = googleToBaiduX(Integer.valueOf(xf.getName()), zoom);
                    File newX = new File(xf.getParent() + File.separator
                            + nX);
                    xf.renameTo(newX);//X轴为文件夹
                    // System.out.println(xf.getName()+"to"+newX.getName());
                }
            }
        }
    }

    private static int googleToBaiduX(int x, int z) {
        int b = baiduX[z - 1];// 395
        int g = googleX[z - 1];// 11:843,12:1685
        // int gx = g + (x-b);// --- 1587+
        int gx = x - g + b;// --- 1587+
        // 谷歌瓦片行编号=[谷歌参照瓦片行编号+(百度行编号 – 百度参照瓦片行编号)]
        return gx;
    }

    private static int googleToBaiduY(int y, int z) {
        int b = baiduY[z - 1];// 147
        int g = googleY[z - 1];// 10:
        // int gy = g - (y-b);//
        int gy = g + b - y;//
        // 谷歌瓦片列编号=[谷歌参照瓦片列编号- (百度列编号 – 百度参照瓦片列编号)] //向上，列为递减
        return gy;
    }


    /// <summary>
/// 中国正常坐标系GCJ02协议的坐标，转到 百度地图对应的 BD09 协议坐标
/// </summary>
/// <param name="lat">维度</param>
/// <param name="lng">经度</param>
    public Double[] Convert_GCJ02_To_BD09(Double lat, Double lng) {
        Double x_pi = 3.14159265358979324 * 3000.0 / 180.0;
        Double x = lng, y = lat;
        Double z = Math.sqrt(x * x + y * y) + 0.00002 * Math.sin(y * x_pi);
        Double theta = Math.atan2(y, x) + 0.000003 * Math.cos(x * x_pi);
        lng = z * Math.cos(theta) + 0.0065;
        lat = z * Math.sin(theta) + 0.006;
        Double[] dd = {lat, lng};
        return dd;
    }

    /// <summary>
/// 百度地图对应的 BD09 协议坐标，转到 中国正常坐标系GCJ02协议的坐标
/// </summary>
/// <param name="lat">维度</param>
/// <param name="lng">经度</param>
    public Double[] Convert_BD09_To_GCJ02(Double lat, Double lng) {
        Double x_pi = 3.14159265358979324 * 3000.0 / 180.0;
        Double x = lng - 0.0065, y = lat - 0.006;
        Double z = Math.sqrt(x * x + y * y) - 0.00002 * Math.sin(y * x_pi);
        Double theta = Math.atan2(y, x) - 0.000003 * Math.cos(x * x_pi);
        Double lng_r = z * Math.cos(theta);
        Double lat_r = z * Math.sin(theta);
        Double[] dd = {lat_r, lng_r};
        return dd;
    }
}
