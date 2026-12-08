import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Day3 {
    public static void main(String[] args) throws IOException {
        List<String> map = new ArrayList<>();
        for (String line : Files.readAllLines(Path.of(args[0]))) {
            if (!line.trim().isEmpty()) {
                map.add(line.trim());
            }
        }
        int rows = map.size();
        int cols = map.get(0).length();

        long count = 0;
        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                if (map.get(y).charAt(x) != '#') {
                    continue;
                }
                for (int s = 1; x + s < cols && y + s < rows; s++) {
                    boolean topRight = map.get(y).charAt(x + s) == '#';
                    boolean bottomLeft = map.get(y + s).charAt(x) == '#';
                    boolean bottomRight = map.get(y + s).charAt(x + s) == '#';
                    if (topRight && bottomLeft && bottomRight) {
                        count++;
                    }
                }
            }
        }

        System.out.println(count);
    }
}
