Set<String> t3 = employees.stream()
        .map(e -> e.name)
        .collect(Collectors.toSet());
