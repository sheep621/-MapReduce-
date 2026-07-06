package org.iflytek.mr.daily;

import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

import java.io.IOException;

public class DailyMarketMapper extends Mapper<LongWritable, Text, Text, DailyMarketWritable> {
    private Text outKey = new Text();
    private DailyMarketWritable outValue = new DailyMarketWritable();

    @Override
    protected void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
        String[] fields = value.toString().split(",");
        if (fields.length == 9) {
            String tradeDate = fields[0];
            String stockCode = fields[2];
            double closePrice = Double.parseDouble(fields[6]);
            long volume = Long.parseLong(fields[7]);
            String alert = fields[8];

            int surgeCount = "VOLUME_SURGE".equals(alert) ? 1 : 0;
            int limitUpCount = "LIMIT_UP".equals(alert) ? 1 : 0;

            // 组合 Key：日期和代码
            outKey.set(tradeDate + "," + stockCode);

            outValue.set(1, closePrice, volume, surgeCount, limitUpCount);

            context.write(outKey, outValue);
        }
    }
}