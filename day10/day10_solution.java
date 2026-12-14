import java.util.*;

public class Main {
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};
    static int[][] bfs(char[][] map, int startX, int startY) {
        int rows = map.length;
        int cols = map[0].length;
        int[][] dist = new int[rows][cols];
        for (int[] row : dist) {
            Arrays.fill(row, -1);
        }
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{startX, startY});
        dist[startX][startY] = 0;
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int x = current[0];
            int y = current[1];
            for (int i = 0; i < 4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];
                if (nx < 0 || nx >= rows || ny < 0 || ny >= cols) {
                    continue;
                }
                if (map[nx][ny] == '#') {
                    continue;
                }
                if (dist[nx][ny] != -1) {
                    continue;
                }
                dist[nx][ny] = dist[x][y] + 1;
                queue.add(new int[]{nx, ny});
            }
        }
        return dist;
    }
    static long solveRegion(List<String> lines) {
        int rows = lines.size();
        int cols = lines.get(0).length();
        char[][] map = new char[rows][cols];
        List<int[]> robots = new ArrayList<>();
        List<int[]> shelters = new ArrayList<>();
        for (int i = 0; i < rows; i++) {
            map[i] = lines.get(i).toCharArray();
            for (int j = 0; j < cols; j++) {
                if (map[i][j] == '@') {
                    robots.add(new int[]{i, j});
                }
                if (map[i][j] == 'S') {
                    shelters.add(new int[]{i, j});
                }
            }
        }
        int robotCount = robots.size();
        int shelterCount = shelters.size();
        if (robotCount > shelterCount) {
            return -1;
        }
        int[][] costs = new int[robotCount][shelterCount];
        for (int i = 0; i < robotCount; i++) {
            int[] robot = robots.get(i);
            int[][] dist = bfs(map, robot[0], robot[1]);
            for (int j = 0; j < shelterCount; j++) {
                int[] shelter = shelters.get(j);
                costs[i][j] = dist[shelter[0]][shelter[1]];
            }
        }
        int states = 1 << shelterCount;
        long INF = Long.MAX_VALUE / 4;
        long[] dp = new long[states];
        Arrays.fill(dp, INF);
        dp[0] = 0;
        for (int i = 0; i < robotCount; i++) {
            long[] next = new long[states];
            Arrays.fill(next, INF);
            for (int mask = 0; mask < states; mask++) {
                if (dp[mask] == INF) {
                    continue;
                }
                if (Integer.bitCount(mask) != i) {
                    continue;
                }
                for (int j = 0; j < shelterCount; j++) {
                    if ((mask & (1 << j)) != 0) {
                        continue;
                    }
                    if (costs[i][j] == -1) {
                        continue;
                    }
                    int newMask = mask | (1 << j);
                    long newCost = dp[mask] + costs[i][j];
                    next[newMask] = Math.min(next[newMask], newCost);
                }
            }
            dp = next;
        }
        long answer = INF;
        for (int mask = 0; mask < states; mask++) {
            if (Integer.bitCount(mask) == robotCount) {
                answer = Math.min(answer, dp[mask]);
            }
        }
        return answer == INF ? -1 : answer;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> region = new ArrayList<>();
        long result = 1;
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.trim().isEmpty()) {
                if (!region.isEmpty()) {
                    long answer = solveRegion(region);
                    System.out.println("Region: " + answer);
                    result *= answer;
                    region.clear();
                }
            } else {
                region.add(line);
            }
        }
        if (!region.isEmpty()) {
            long answer = solveRegion(region);
            System.out.println("Region: " + answer);
            result *= answer;
        }
        System.out.println("Final result: " + result);
        sc.close();
    }
}
