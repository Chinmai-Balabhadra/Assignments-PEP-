List<Employee> t5 = employees.stream()
        .sorted((a, b) -> Integer.compare(b.salary, a.salary))
        .skip(1)
        .limit(2)
        .toList();
