import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day4 {
    public static void main(String[] args) throws IOException {
        long total = 0;

        for (String line : Files.readAllLines(Path.of(args[0]))) {
            String barcode = line.trim();
            if (barcode.isEmpty()) {
                continue;
            }
            total += shortestInstructions(barcode);
        }

        System.out.println(total);
    }

    // a legkisebb ismétlődési hossz (p), amivel a vonalkód előállítható
    static int shortestInstructions(String barcode) {
        int n = barcode.length();

        for (int p = 1; p < n; p++) {
            if (fits(barcode, p)) {
                return p;
            }
        }
        return n;   // a teljes vonalkód mindig működik
    }

    // igaz, ha a p hosszú utasítássor ismétlésével kijön a vonalkód
    static boolean fits(String barcode, int p) {
        for (int start = 0; start < p; start++) {
            char known = '?';   // ebben az oszlopban eddig látott szín

            for (int i = start; i < barcode.length(); i += p) {
                char c = barcode.charAt(i);
                if (c == '?') {
                    continue;
                }
                if (known == '?') {
                    known = c;
                } else if (known != c) {
                    return false;   // két különböző szín ugyanabba az oszlopba
                }
            }
        }
        return true;
    }
}
