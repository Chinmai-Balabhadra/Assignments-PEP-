Set<String> t6 = employees.stream()
        .flatMap(e -> e.skills.stream())
        .collect(Collectors.toSet());
