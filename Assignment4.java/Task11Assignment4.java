List<String> t11 = employees.stream()
        .filter(e -> e.dept.equals("IT"))
        .filter(e -> e.salary > 60000)
        .flatMap(e -> e.skills.stream())
        .distinct()
        .sorted()
        .limit(3)
        .toList();
