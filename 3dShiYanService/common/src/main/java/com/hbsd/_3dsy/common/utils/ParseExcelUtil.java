package com.hbsd._3dsy.common.utils;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class ParseExcelUtil {
    /**解析文件
     * @parm  inputStream 文件输入流 ,要解析的Excel文件输入流
     * @parm  suffix 文件后缀名
     * @param  startRow  从第几行读取数据
     * @return List<String[]> 集合中的一个元素对应一行解析数据
     *                         元素为字符串数组类型,数组中的每个元素对应一列数据
     *
     */
    public List<String[]> rosolveFile(InputStream is, String suffix,
                                      int startRow) throws IOException {
        Workbook xssfWorkbook = null;
        if ("xls".equals(suffix)) {
            xssfWorkbook = new HSSFWorkbook(is);//HSSFWorkbook为Excel的文档对象
        } else if ("xlsx".equals(suffix)) {
            xssfWorkbook = new XSSFWorkbook(is);
        }
        Sheet xssfSheet = xssfWorkbook.getSheetAt(0); //Sheet 为excel的表单
        if (xssfSheet == null) {
            return null;
        }
        ArrayList<String[]> list = new ArrayList<String[]>();
        int lastRowNum = xssfSheet.getLastRowNum();
        for (int rowNum = startRow; rowNum <= lastRowNum; rowNum++) {
            if (xssfSheet.getRow(rowNum) != null) {
                Row xssfRow = xssfSheet.getRow(rowNum);// Row excel的行
                short firstCellNum = xssfRow.getFirstCellNum();
                short lastCellNum = xssfRow.getLastCellNum();
                if (firstCellNum != lastCellNum) {
                    String[] values = new String[lastCellNum];
                    for (int cellNum = firstCellNum; cellNum < lastCellNum; cellNum++) {
                        Cell xssfCell = xssfRow.getCell(cellNum);//Cell excel的格子单元
                        if (xssfCell == null) {
                            values[cellNum] = "";
                        } else {
                            values[cellNum] = parseExcel(xssfCell);
                        }
                    }
                    list.add(values);
                }
            }
        }
        return list;
    }
    //判断每一个单元格里的内容类型
    private String parseExcel(Cell cell) {
        String result = null;
        DecimalFormat df = new DecimalFormat("0");  //格式化number String字符
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");  //日期格式化
        DecimalFormat df2 = new DecimalFormat("0.00");  //格式化数字
        if(cell==null||cell.equals(null) || cell.getCellType() == CellType.BLANK){
            result="null";
        }else {
            //判断数据类型
            switch (cell.getCellType()) {
                case FORMULA: result = "" + cell.getCellFormula();
                    break;
                case NUMERIC:
                    if ("General".equals(cell.getCellStyle().getDataFormatString())) {
                        result = df.format(cell.getNumericCellValue());
                    } else if ("m/d/yy".equals(cell.getCellStyle().getDataFormatString())) {
                        result = sdf.format(cell.getDateCellValue());
                    } else {
                        result = df2.format(cell.getNumericCellValue());
                    }
                    break;
                case STRING:result = "" +cell.getRichStringCellValue().getString();
                    break;
                case BOOLEAN: result =""+ cell.getBooleanCellValue();
                    break;
                case BLANK: result = null;
                    break;
                default:
                    break;
            }
        }
        return result;
    }
}




