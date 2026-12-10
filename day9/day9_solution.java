import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Day9 {
    // a hat lehetséges alak: | - F 7 L J
    static final String SHAPES = "|-F7LJ";
    static final long[] PRINT_TIME = { 2, 3, 5, 7, 11, 13 };

    // irányok bitjei: fel = 1, le = 2, balra = 4, jobbra = 8
    static final int UP = 1;
    static final int DOWN = 2;
    static final int LEFT = 4;
    static final int RIGHT = 8;

    // melyik alak melyik irányokba csatlakozik
    static final int[] CONNECTS = {
        UP | DOWN,      // |
        LEFT | RIGHT,   // -
        DOWN | RIGHT,   // F
        DOWN | LEFT,    // 7
        UP | RIGHT,     // L
        UP | LEFT       // J
    };

    static int[] dRow = { -1, 1, 0, 0 };
    static int[] dCol = { 0, 0, -1, 1 };
    static int[] dirBit = { UP, DOWN, LEFT, RIGHT };
    static int[] opposite = { DOWN, UP, RIGHT, LEFT };

    static int rows;
    static int cols;
    static boolean[][] obstruction;
    static int[][] candidates;   // mező -> a még lehetséges alakok bitmaszkja

    public static void main(String[] args) throws IOException {
        List<String> board = new ArrayList<>();
        for (String line : Files.readAllLines(Path.of(args[0]))) {
            if (!line.trim().isEmpty()) {
                board.add(line.trim());
            }
        }
        rows = board.size();
        cols = board.get(0).length();

        obstruction = new boolean[rows][cols];
        candidates = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                char ch = board.get(r).charAt(c);
                if (ch == '#') {
                    obstruction[r][c] = true;
                } else if (ch == '.') {
                    candidates[r][c] = (1 << SHAPES.length()) - 1;   // bármelyik alak lehet
                } else {
                    candidates[r][c] = 1 << SHAPES.indexOf(ch);      // ismert alak
                }
            }
        }

        // addig szűkítjük a lehetőségeket, amíg változik valami
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (obstruction[r][c]) {
                        continue;
                    }
                    for (int s = 0; s < SHAPES.length(); s++) {
                        if ((candidates[r][c] & (1 << s)) != 0 && !fits(r, c, s)) {
                            candidates[r][c] &= ~(1 << s);
                            changed = true;
                        }
                    }
                }
            }
        }

        // a nyomtatási idő: az egyértelműen meghatározott alakok összege
        long total = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int mask = candidates[r][c];
                if (!obstruction[r][c] && Integer.bitCount(mask) == 1) {
                    int shape = Integer.numberOfTrailingZeros(mask);
                    long factor = 1 + r + 1000L * c;
                    total += PRINT_TIME[shape] * factor;
                }
            }
        }
        System.out.println(total);
    }

    // igaz, ha az (r, c) mezőre az s alak beleférne a szomszédaihoz képest
    static boolean fits(int r, int c, int s) {
        for (int d = 0; d < 4; d++) {
            boolean connects = (CONNECTS[s] & dirBit[d]) != 0;
            int nr = r + dRow[d];
            int nc = c + dCol[d];

            if (connects) {
                // csatlakozni csak akkor lehet, ha a szomszéd is csatlakozhat vissza
                if (!neighborMayConnect(nr, nc, opposite[d])) {
                    return false;
                }
            } else {
                // ha nem csatlakozunk, a szomszédnak sem kell kötelezően felénk csatlakoznia
                if (!neighborMayNotConnect(nr, nc, opposite[d])) {
                    return false;
                }
            }
        }
        return true;
    }

    // igaz, ha a szomszéd egyik lehetséges alakja a megadott irányba csatlakozik
    static boolean neighborMayConnect(int r, int c, int direction) {
        if (r < 0 || r >= rows || c < 0 || c >= cols || obstruction[r][c]) {
            return false;
        }
        for (int s = 0; s < SHAPES.length(); s++) {
            if ((candidates[r][c] & (1 << s)) != 0 && (CONNECTS[s] & direction) != 0) {
                return true;
            }
        }
        return false;
    }

    // igaz, ha a szomszéd egyik lehetséges alakja NEM csatlakozik a megadott irányba
    static boolean neighborMayNotConnect(int r, int c, int direction) {
        if (r < 0 || r >= rows || c < 0 || c >= cols || obstruction[r][c]) {
            return true;
        }
        for (int s = 0; s < SHAPES.length(); s++) {
            if ((candidates[r][c] & (1 << s)) != 0 && (CONNECTS[s] & direction) == 0) {
                return true;
            }
        }
        return false;
    }
}
