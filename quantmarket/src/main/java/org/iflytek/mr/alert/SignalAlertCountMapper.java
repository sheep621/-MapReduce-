package org.iflytek.mr.alert;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

import java.io.IOException;

public class SignalAlertCountMapper extends Mapper<LongWritable, Text, Text, IntWritable> {
    private Text outKey = new Text();
    // 每次遇到一个信号，就记为 1 次
    private IntWritable outValue = new IntWritable(1);

    @Override
    protected void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
        // 读取由上一步清洗输出的一行优质数据
        String line = value.toString();
        String[] fields = line.split(",");


        if (fields.length == 9) {
            String signal = fields[8];
            outKey.set(signal);
            context.write(outKey, outValue);
        }
    }
}