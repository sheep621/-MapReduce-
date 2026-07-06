package org.iflytek.mr.daily;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class DailyMarketDriver {
    public static void main(String[] args) throws Exception {
        Configuration conf = new Configuration();
        conf.set("mapreduce.framework.name", "local");

        Job job = Job.getInstance(conf, "Daily Market Aggregation");

        job.setJarByClass(DailyMarketDriver.class);
        job.setMapperClass(DailyMarketMapper.class);
        job.setReducerClass(DailyMarketReducer.class);

        job.setMapOutputKeyClass(Text.class);
        job.setMapOutputValueClass(DailyMarketWritable.class);
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(NullWritable.class);


        FileInputFormat.setInputPaths(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        System.out.println("日线宽表聚合 MapReduce 任务开始执行...");
        boolean result = job.waitForCompletion(true);
        System.out.println("任务执行状态: " + (result ? "成功" : "失败"));
        System.exit(result ? 0 : 1);
    }
}