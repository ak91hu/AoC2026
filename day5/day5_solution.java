import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day5 {
    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of(args[0]));

        // a gombok a szögletes zárójelek között vannak: [9] [*9] [/2] ...
        List<String> buttons = new ArrayList<>();
        Matcher m = Pattern.compile("\\[([^\\]]*)\\]").matcher(input);
        while (m.find()) {
            buttons.add(m.group(1));
        }

        // az eddig elért számok (0 gombnyomás után: csak a 0)
        Set<Long> reached = new HashSet<>();
        reached.add(0L);

        // a legutóbbi lépésben elért számok
        Set<Long> frontier = new HashSet<>();
        frontier.add(0L);

        for (int step = 1; step <= 3; step++) {
            Set<Long> next = new HashSet<>();
            for (long value : frontier) {
                for (String button : buttons) {
                    next.add(press(value, button));
                }
            }
            reached.addAll(next);
            frontier = next;
        }

        long sum = 0;
        for (long value : reached) {
            sum += value;
        }
        System.out.println(sum);
    }

    // egy gombnyomás hatása a kijelzőn lévő értékre
    static long press(long value, String button) {
        String shown = Long.toString(value);

        if (button.equals("oct")) {
            return Long.parseLong(Long.toOctalString(value));
        }
        if (button.equals("bksp")) {
            if (shown.length() == 1) {
                return 0;
            }
            return Long.parseLong(shown.substring(0, shown.length() - 1));
        }
        if (button.startsWith("*")) {
            return value * Long.parseLong(button.substring(1));
        }
        if (button.startsWith("/")) {
            return value / Long.parseLong(button.substring(1));
        }
        if (button.contains("->")) {
            String[] parts = button.split("->");
            return Long.parseLong(shown.replace(parts[0], parts[1]));
        }
        // szám gomb: a végére fűzi (0 helyett simán A lesz)
        if (value == 0) {
            return Long.parseLong(button);
        }
        return Long.parseLong(shown + button);
    }
}
