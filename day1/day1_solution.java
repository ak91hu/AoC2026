Map<Long, Long> counts = Files.readAllLines(Path.of("input.txt")).stream()
        .map(s -> s.trim())
        .filter(s -> !s.isEmpty())
        .collect(Collectors.groupingBy(s -> Long.parseLong(s), Collectors.counting()));

long result = counts.entrySet().stream()
        .sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))
        .limit(3)
        .mapToLong(e -> e.getKey())
        .reduce(1L, (a, b) -> Math.multiplyExact(a, b));
