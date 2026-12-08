import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Day6 {
    public static void main(String[] args) throws IOException {
        Map<Integer, Set<Integer>> graph = new HashMap<>();

        for (String line : Files.readAllLines(Path.of(args[0]))) {
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split("-");
            int light = Integer.parseInt(parts[0]);
            for (String other : parts[1].split(",")) {
                int neighbor = Integer.parseInt(other.trim());
                // a kapcsolatok nem irányítottak, mindkét irányba felvesszük
                graph.computeIfAbsent(light, k -> new HashSet<>()).add(neighbor);
                graph.computeIfAbsent(neighbor, k -> new HashSet<>()).add(light);
            }
        }

        // a sarkok azok a fények, amelyekhez pontosan 2 vezeték csatlakozik
        List<Integer> corners = new ArrayList<>();
        for (int light : graph.keySet()) {
            if (graph.get(light).size() == 2) {
                corners.add(light);
            }
        }

        // minden sarokból megmérjük a távolságot az összes fényig
        List<Map<Integer, Integer>> distances = new ArrayList<>();
        for (int corner : corners) {
            distances.add(bfs(graph, corner));
        }

        // a középső fény az, ami mind a 4 saroktól ugyanolyan messze van
        for (int light : graph.keySet()) {
            boolean allEqual = true;
            int first = distances.get(0).get(light);
            for (Map<Integer, Integer> d : distances) {
                if (d.get(light) != first) {
                    allEqual = false;
                }
            }
            if (allEqual) {
                System.out.println(light);
            }
        }
    }

    // szélességi keresés: hány vezetéken át érhető el az egyes fény a start-ból
    static Map<Integer, Integer> bfs(Map<Integer, Set<Integer>> graph, int start) {
        Map<Integer, Integer> dist = new HashMap<>();
        Queue<Integer> queue = new ArrayDeque<>();
        dist.put(start, 0);
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            for (int next : graph.get(current)) {
                if (!dist.containsKey(next)) {
                    dist.put(next, dist.get(current) + 1);
                    queue.add(next);
                }
            }
        }
        return dist;
    }
}
