package org.iflytek.mr.daily;

import org.apache.hadoop.io.Writable;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class DailyMarketWritable implements Writable {
    private int recordCount;      // 记录条数 (用于算均值)
    private double closePriceSum; // 收盘价总和
    private long volumeSum;       // 当日总成交量
    private int volumeSurgeCount; // 底部放量次数
    private int limitUpCount;     // 突破涨停次数


    public DailyMarketWritable() {}

    public void set(int recordCount, double closePriceSum, long volumeSum, int volumeSurgeCount, int limitUpCount) {
        this.recordCount = recordCount;
        this.closePriceSum = closePriceSum;
        this.volumeSum = volumeSum;
        this.volumeSurgeCount = volumeSurgeCount;
        this.limitUpCount = limitUpCount;
    }

    // Getters
    public int getRecordCount() { return recordCount; }
    public double getClosePriceSum() { return closePriceSum; }
    public long getVolumeSum() { return volumeSum; }
    public int getVolumeSurgeCount() { return volumeSurgeCount; }
    public int getLimitUpCount() { return limitUpCount; }

    @Override
    public void write(DataOutput out) throws IOException {
        out.writeInt(recordCount);
        out.writeDouble(closePriceSum);
        out.writeLong(volumeSum);
        out.writeInt(volumeSurgeCount);
        out.writeInt(limitUpCount);
    }

    @Override
    public void readFields(DataInput in) throws IOException {
        recordCount = in.readInt();
        closePriceSum = in.readDouble();
        volumeSum = in.readLong();
        volumeSurgeCount = in.readInt();
        limitUpCount = in.readInt();
    }
}