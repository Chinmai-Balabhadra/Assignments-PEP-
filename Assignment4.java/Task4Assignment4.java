List<Employee> t4 = employees.stream()
        .sorted((a, b) -> Integer.compare(b.salary, a.salary))
        .toList();
