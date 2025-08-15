package com.hbsd._3dsy.common.utils;

import org.dom4j.*;
import org.dom4j.tree.DefaultElement;

import java.io.IOException;
import java.util.*;

public class ParseXmlUtil {
    /**
     * 读取xml
     *
     * @param document 转换成xml
     * @param map      缓存
     * @param startRow 从第几行开始是有效数据
     * @param startRow 读取数据的最大列数
     * @return
     * @throws IOException
     */
    public List<String[]> rosolveFile(Document document, Map map, int startRow, int maxColumn) throws IOException {
        ArrayList<String[]> list = new ArrayList<String[]>();
        // 读取xml list
        List nodeList = document.selectNodes("/Workbook:Workbook/Workbook:Worksheet/Workbook:Table/Workbook:Row");
        // 迭代器每一行
        Iterator iter = nodeList.iterator();
        int i = 0;
        while (iter.hasNext()) {
            // 1. 定义一行
            Element ownerElement = (Element) iter.next();
            // 2. 指定可以跳过第几行
            i++;
            if (i <= startRow) {
                continue;
            }

            // 3. 读取每一行的所有单元格
            String[] cellList = new String[maxColumn];
            XPath ownerXPath = ownerElement.createXPath("Workbook:Cell");
            ownerXPath.setNamespaceURIs(map);
            List nodes = ownerXPath.selectNodes(ownerElement); // 获取一行所有的列
            Iterator nodeiter = nodes.iterator();
            int k = 0;
            // 迭代每一个单元格
            while (nodeiter.hasNext()) {
                if (k < maxColumn) {
                    // 3.1 定义一个单元格
                    Element cellElement = (Element) nodeiter.next();
                    QName qName = cellElement.getQName("ss:Index");
                    Attribute indexAttr = cellElement.attribute(qName);
                    if (indexAttr != null) {
                        k = Integer.valueOf(indexAttr.getValue()) - 1;
                    }
                    // 3.2 读取一个cell内的内容
                    cellList[k] = getXmlCellStringValue(cellElement, map);
                    k++;
                } else {
                    break;
                }
            }
            list.add(cellList);
        }
        return list;
    }

    /**
     * 读取一个cell内的内容
     *
     * @param cellElement
     * @param map
     * @return
     */
    String getXmlCellStringValue(Element cellElement, Map map) {
        XPath xPath = cellElement.createXPath("Workbook:Data");
        xPath.setNamespaceURIs(map);
        Element node = (DefaultElement) xPath.selectSingleNode(cellElement);
        if (node != null) {
            return node.getStringValue();
        } else {
            return "";
        }
    }

}
