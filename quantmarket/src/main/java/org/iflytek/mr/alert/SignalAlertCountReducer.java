package org.iflytek.mr.alert;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

import java.io.IOException;

public class SignalAlertCountReducer extends Reducer<Text, IntWritable, Text, IntWritable> {
    private IntWritable outValue = new IntWritable();

    @Override
    protected void reduce(Text key, Iterable<IntWritable> values, Context context) throws IOException, InterruptedException {
        int sum = 0;
        // 遍历迭代器，将所有的 1 累加
        for (IntWritable val : values) {
            sum += val.get();
        }


        outValue.set(sum);
        context.write(key, outValue);
    }
}