package org.iflytek; // 对齐你现在的包名

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class MarketDataGenerator {


    private static final String OUTPUT_DIR = "C:\\Users\\admin\\Desktop\\output\\";
    private static final String FILE_NAME = "market_raw.csv";


    private static final String[] STOCK_CODES = {"S001", "S002", "S003", "S004", "S005"};
    private static final String[] ALERT_LEVELS = {"NORMAL", "NORMAL", "NORMAL", "NORMAL", "VOLUME_SURGE", "LIMIT_UP"};


    public static void main(String[] args) {
        File dir = new File(OUTPUT_DIR);
        if (!dir.exists()) {
            dir.mkdirs(); // 确保目录存在
        }

        File outputFile = new File(OUTPUT_DIR + FILE_NAME);
        Random random = new Random();
        DecimalFormat df = new DecimalFormat("0.00");
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

        // 模拟生成 2026-05-01 到 2026-05-07 的数据
        LocalDate startDate = LocalDate.of(2026, 5, 1);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))) {
            int totalRecords = 0;

            for (int day = 0; day < 7; day++) {
                LocalDate currentDate = startDate.plusDays(day);

                for (String stockCode : STOCK_CODES) {
                    // 每天每只标的生成 20 条模拟日内分钟数据
                    LocalTime time = LocalTime.of(9, 30);
                    double basePrice = 10.0 + random.nextDouble() * 40.0; // 基础价格 10~50

                    for (int i = 0; i < 20; i++) {
                        double open = basePrice + (random.nextDouble() - 0.5);
                        double high = open + random.nextDouble() * 0.5;
                        double low = open - random.nextDouble() * 0.5;
                        double close = low + random.nextDouble() * (high - low);
                        int volume = 1000 + random.nextInt(9000); // 成交量 1000~10000
                        String alert = ALERT_LEVELS[random.nextInt(ALERT_LEVELS.length)];

                        // 格式：日期,时间,标的代码,开盘价,最高价,最低价,收盘价,成交量,异动告警
                        String line = String.format("%s,%s,%s,%s,%s,%s,%s,%d,%s\n",
                                currentDate.format(dateFormatter),
                                time.format(timeFormatter),
                                stockCode,
                                df.format(open),
                                df.format(high),
                                df.format(low),
                                df.format(close),
                                volume,
                                alert
                        );

                        bw.write(line);
                        time = time.plusMinutes(5); // 5分钟K线
                        totalRecords++;
                    }
                }
            }
            System.out.println("数据生成完毕！文件路径: " + outputFile.getAbsolutePath());
            System.out.println("共生成记录数: " + totalRecords);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
