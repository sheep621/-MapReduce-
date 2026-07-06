package org.iflytek.mr.alert;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class SignalAlertCountDriver {
    public static void main(String[] args) throws Exception {
        Configuration conf = new Configuration();
        conf.set("mapreduce.framework.name", "local");

        Job job = Job.getInstance(conf, "Quant Signal Alert Count");

        job.setJarByClass(SignalAlertCountDriver.class);
        job.setMapperClass(SignalAlertCountMapper.class);
        job.setReducerClass(SignalAlertCountReducer.class);

        // 设置 Mapper 和 Reducer 的输出类型
        job.setMapOutputKeyClass(Text.class);
        job.setMapOutputValueClass(IntWritable.class);
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(IntWritable.class);



        FileInputFormat.setInputPaths(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        System.out.println("多头信号统计 MapReduce 任务开始执行...");
        boolean result = job.waitForCompletion(true);
        System.out.println("任务执行状态: " + (result ? "成功" : "失败"));
        System.exit(result ? 0 : 1);
    }
}