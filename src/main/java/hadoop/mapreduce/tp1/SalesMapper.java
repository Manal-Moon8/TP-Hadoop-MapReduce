 package hadoop.mapreduce.tp1;

import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SalesMapper extends Mapper<Object, Text, Text, DoubleWritable> {

    // Format:
    // 2012-01-01  09:00  San Jose  Men's Clothing  214.05  Amex
    // City can contain spaces, Category can contain spaces
    private static final Pattern LINE_PATTERN = Pattern.compile(
            "^(\\S+)\\s+(\\S+)\\s+(.+?)\\s+(.+?)\\s+([0-9]+(?:\\.[0-9]+)?)\\s+(\\S+)\\s*$"
    );

    private final Text store = new Text();
    private final DoubleWritable amountWritable = new DoubleWritable();

    @Override
    public void map(Object key, Text value, Context context) throws IOException, InterruptedException {
        String line = value.toString().trim();
        if (line.isEmpty()) return;

        Matcher m = LINE_PATTERN.matcher(line);
        if (!m.matches()) return;

        String city = m.group(3).trim();     // City / Store
        String amountStr = m.group(5).trim(); // Price

        try {
            double amount = Double.parseDouble(amountStr);
            store.set(city);
            amountWritable.set(amount);
            context.write(store, amountWritable);
        } catch (NumberFormatException e) {
            // ignore
        }
    }
}
