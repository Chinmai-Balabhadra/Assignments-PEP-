Map<String, List<Employee>> t9 = employees.stream()
        .collect(Collectors.groupingBy(e -> e.dept));
