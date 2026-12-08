import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day7 {
    static Map<String, String> rules = new HashMap<>();
    static Map<String, long[]> known = new HashMap<>();

    static Pattern atPattern = Pattern.compile("(\\w+) is at ([+-]?\\d+),([+-]?\\d+)");
    static Pattern fromPattern = Pattern.compile("(\\w+) is ([+-]?\\d+),([+-]?\\d+) from (\\w+)");
    static Pattern betweenPattern = Pattern.compile("(\\w+) is between (\\w+) and (\\w+)");

    public static void main(String[] args) throws IOException {
        for (String line : Files.readAllLines(Path.of(args[0]))) {
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }
            String name = line.split(" ")[0];
            rules.put(name, line);
        }

        long[] shovel = locate("SHOVEL");
        System.out.println(shovel[0] + "," + shovel[1]);
    }
  
    static long[] locate(String name) {
        if (known.containsKey(name)) {
            return known.get(name);
        }

        String line = rules.get(name);
        long[] result;

        Matcher m = atPattern.matcher(line);
        if (m.matches()) {
            result = new long[] { Long.parseLong(m.group(2)), Long.parseLong(m.group(3)) };
        } else if ((m = fromPattern.matcher(line)).matches()) {
            long[] base = locate(m.group(4));
            result = new long[] { base[0] + Long.parseLong(m.group(2)), base[1] + Long.parseLong(m.group(3)) };
        } else if ((m = betweenPattern.matcher(line)).matches()) {
            long[] a = locate(m.group(2));
            long[] b = locate(m.group(3));
            if ((a[0] + b[0]) % 2 != 0 || (a[1] + b[1]) % 2 != 0) {
                System.err.println("Figyelem: nem egész felezőpont: " + name);
            }
            result = new long[] { (a[0] + b[0]) / 2, (a[1] + b[1]) / 2 };
        } else {
            throw new IllegalStateException("Ismeretlen sor: " + line);
        }

        known.put(name, result);
        return result;
    }
}
