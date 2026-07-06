package org.iflytek.visual;

import java.io.*;

public class ChartDataGenerator {
    private static final String RANK_FILE = "C:\\Users\\admin\\Desktop\\quantmarket\\output\\factor_rank.csv";
    private static final String ALERT_FILE = "C:\\Users\\admin\\Desktop\\quantmarket\\output\\alert_count.txt";
    private static final String TREND_FILE = "C:\\Users\\admin\\Desktop\\quantmarket\\output\\market_trend.csv";
    private static final String OUTPUT_JS = "C:\\Users\\admin\\Desktop\\quantmarket\\output\\echarts_data.js";

    public static void main(String[] args) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(OUTPUT_JS))) {
            // ... 1. 解析排行数据
            StringBuilder stockCodes = new StringBuilder("['");
            StringBuilder limitUpCounts = new StringBuilder("[");
            StringBuilder surgeCounts = new StringBuilder("[");
            BufferedReader rankReader = new BufferedReader(new FileReader(RANK_FILE));
            String line; boolean first = true;
            while ((line = rankReader.readLine()) != null) {
                String[] fields = line.split(",");
                if (fields.length >= 4) {
                    if (!first) { stockCodes.append("', '"); limitUpCounts.append(", "); surgeCounts.append(", "); }
                    stockCodes.append(fields[0]); surgeCounts.append(fields[2]); limitUpCounts.append(fields[3]);
                    first = false;
                }
            }
            rankReader.close(); stockCodes.append("']"); limitUpCounts.append("]"); surgeCounts.append("]");
            bw.write("var xAxisData = " + stockCodes.toString() + ";\n");
            bw.write("var limitUpData = " + limitUpCounts.toString() + ";\n");
            bw.write("var surgeData = " + surgeCounts.toString() + ";\n\n");

            // ... 2. 解析告警词频  ...
            StringBuilder alertData = new StringBuilder("[\n");
            BufferedReader alertReader = new BufferedReader(new FileReader(ALERT_FILE));
            first = true;
            while ((line = alertReader.readLine()) != null) {
                String[] fields = line.split("\t");
                if (fields.length == 2) {
                    if (!first) alertData.append(",\n");
                    alertData.append("  { value: ").append(fields[1]).append(", name: '").append(fields[0]).append("' }");
                    first = false;
                }
            }
            alertReader.close(); alertData.append("\n];\n\n");
            bw.write("var alertPieData = " + alertData.toString() + ";\n");

            // --- 3. 解析大盘趋势数据 ---
            StringBuilder trendDates = new StringBuilder("['");
            StringBuilder trendPrices = new StringBuilder("[");
            BufferedReader trendReader = new BufferedReader(new FileReader(TREND_FILE));
            first = true;
            while ((line = trendReader.readLine()) != null) {
                String[] fields = line.split(",");
                if (fields.length >= 2) {
                    if (!first) { trendDates.append("', '"); trendPrices.append(", "); }
                    trendDates.append(fields[0]); // 日期
                    trendPrices.append(fields[1]); // 均价
                    first = false;
                }
            }
            trendReader.close(); trendDates.append("']"); trendPrices.append("]");
            bw.write("var trendDates = " + trendDates.toString() + ";\n");
            bw.write("var trendPrices = " + trendPrices.toString() + ";\n");

            System.out.println("数据拓展升级完毕！成功生成 JS 文件：" + OUTPUT_JS);
        } catch (IOException e) { e.printStackTrace(); }
    }
}