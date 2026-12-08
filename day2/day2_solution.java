import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day2 {
    public static void main(String[] args) throws IOException {
        String program = Files.readString(Path.of("input.txt")).trim();
        String colors = "roygbv";

        int position = 0;   // piroson (r) indul, ez a 0. index
        long total = 0;

        for (char c : program.toCharArray()) {
            int target = colors.indexOf(c);
            int distance = (target - position + 6) % 6;
            if (distance == 0) {
                distance = 6;   // ugyanaz a szín: egy teljes kör
            }
            total += distance;
            position = target;
        }

        System.out.println(total);
    }
}
