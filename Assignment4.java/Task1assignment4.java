List<Employee> t1 = employees.stream()
        .filter(e -> e.salary > 60000)
        .toList();
