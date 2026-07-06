package org.iflytek.mr.clean;

import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

import java.io.IOException;


public class MarketCleanReducer extends Reducer<Text, Text, Text, NullWritable> {

    @Override
    protected void reduce(Text key, Iterable<Text> values, Context context) throws IOException, InterruptedException {
        // 相同股票代码(Key)的数据会汇聚到 values 迭代器中
        for (Text value : values) {
            // 将优质数据原样输出，Value 留空位
            context.write(value, NullWritable.get());
        }
    }
}