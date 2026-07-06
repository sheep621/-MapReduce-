package org.iflytek.mr.daily;

import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

import java.io.IOException;
import java.text.DecimalFormat;

public class DailyMarketReducer extends Reducer<Text, DailyMarketWritable, Text, NullWritable> {
    private Text outLine = new Text();
    private DecimalFormat df = new DecimalFormat("0.00");

    @Override
    protected void reduce(Text key, Iterable<DailyMarketWritable> values, Context context) throws IOException, InterruptedException {
        int totalRecords = 0;
        double totalClosePrice = 0.0;
        long totalVolume = 0;
        int totalSurge = 0;
        int totalLimitUp = 0;

        for (DailyMarketWritable val : values) {
            totalRecords += val.getRecordCount();
            totalClosePrice += val.getClosePriceSum();
            totalVolume += val.getVolumeSum();
            totalSurge += val.getVolumeSurgeCount();
            totalLimitUp += val.getLimitUpCount();
        }

        if (totalRecords > 0) {
            // 计算均价
            double avgClose = totalClosePrice / totalRecords;


            // 日期,代码,有效记录数,均价,总成交量,底部放量次数,强势突破次数
            String resultLine = String.format("%s,%d,%s,%d,%d,%d",
                    key.toString(),      // 本身就是 "日期,代码"
                    totalRecords,
                    df.format(avgClose),
                    totalVolume,
                    totalSurge,
                    totalLimitUp
            );

            outLine.set(resultLine);
            context.write(outLine, NullWritable.get());
        }
    }
}