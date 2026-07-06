package org.iflytek.mr.clean;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class MarketCleanDriver {
    public static void main(String[] args) throws Exception {

        Configuration conf = new Configuration();


        conf.set("mapreduce.framework.name", "local");

        Job job = Job.getInstance(conf, "Quant Market Data Clean");


        job.setJarByClass(MarketCleanDriver.class);
        job.setMapperClass(MarketCleanMapper.class);
        job.setReducerClass(MarketCleanReducer.class);


        job.setMapOutputKeyClass(Text.class);
        job.setMapOutputValueClass(Text.class);
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(NullWritable.class);

        //配置输入输出路径


        FileInputFormat.setInputPaths(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        // 提交 Job 并打印运行日志
        System.out.println("数据清洗 MapReduce 任务开始执行...");
        boolean result = job.waitForCompletion(true);
        System.out.println("任务执行状态: " + (result ? "成功" : "失败"));
        System.exit(result ? 0 : 1);
    }
}