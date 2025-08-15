package com.hbsd._3dsy.common.utils;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFDateUtil;
import org.apache.poi.ss.usermodel.*;

import java.text.DecimalFormat;

public class PoiUtil {

    public static String getCellStringValue(Workbook wb, Cell cell) {
        //判断是否为null或空串
        if (cell == null || cell.toString().trim().equals("")) {
            return "";
        }
        String cellValue = "";
        CellType cellType = cell.getCellType();
        if (cellType == CellType.FORMULA) { //表达式类型
            FormulaEvaluator evaluator=wb.getCreationHelper().createFormulaEvaluator();
            cellType = evaluator.evaluate(cell).getCellType();
        }

        if (cellType.equals(CellType.STRING)) {
            cellValue = cell.getStringCellValue().trim();
            cellValue = StringUtils.isEmpty(cellValue) ? "" : cellValue;
        } else if (cellType.equals(CellType.BOOLEAN)) {
            cellValue = String.valueOf(cell.getBooleanCellValue());
        } else if (cellType.equals(CellType.NUMERIC)) {
            if (HSSFDateUtil.isCellDateFormatted(cell)) {  //判断日期类型

                cellValue = CommonUtil.getDateString(cell.getDateCellValue(), "yyyy-MM-dd");
            } else {  //否
                cellValue = new DecimalFormat("#.######").format(cell.getNumericCellValue());
            }
        } else {
            cellValue = "";
        }
        return cellValue;
    }

}
