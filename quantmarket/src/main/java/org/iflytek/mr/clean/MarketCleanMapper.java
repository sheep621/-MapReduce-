package org.iflytek.mr.clean;

import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

import java.io.IOException;

public class MarketCleanMapper extends Mapper<LongWritable, Text, Text, Text> {
    private Text outKey = new Text();
    private Text outValue = new Text();

    @Override
    protected void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {

        String line = value.toString();


        String[] fields = line.split(",");

        //校验长度
        if (fields.length == 9) {
            try {
                // 清洗：提取收盘价(下标6)和成交量(下标7)进行业务
                double closePrice = Double.parseDouble(fields[6]);
                int volume = Integer.parseInt(fields[7]);

                // 业务规则：价格必须大于0，成交量不能为负数
                if (closePrice > 0 && volume >= 0) {
                    outKey.set(fields[2]); // 使用股票代码(S001)作为 Key
                    outValue.set(line);    // 将这行干净的数据作为 Value 往下传
                    context.write(outKey, outValue);
                }
            } catch (NumberFormatException e) {

            }
        }
    }
}