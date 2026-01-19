 package hadoop.mapreduce.tp1;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class TotalSalesByStore {
    public static void main(String[] args) throws Exception {

        if (args.length != 2) {
            System.err.println("Usage: TotalSalesByStore <input> <output>");
            System.exit(2);
        }

        // IMPORTANT: load Hadoop cluster configs so it knows HDFS
        Configuration conf = new Configuration();
        conf.addResource(new Path("/usr/local/hadoop/etc/hadoop/core-site.xml"));
        conf.addResource(new Path("/usr/local/hadoop/etc/hadoop/hdfs-site.xml"));
        conf.addResource(new Path("/usr/local/hadoop/etc/hadoop/mapred-site.xml"));
        conf.addResource(new Path("/usr/local/hadoop/etc/hadoop/yarn-site.xml"));

        Job job = Job.getInstance(conf, "total sales by store");
        job.setJarByClass(TotalSalesByStore.class);

        job.setMapperClass(SalesMapper.class);
        job.setReducerClass(SalesReducer.class);

        job.setMapOutputKeyClass(Text.class);
        job.setMapOutputValueClass(DoubleWritable.class);

        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(DoubleWritable.class);

        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
