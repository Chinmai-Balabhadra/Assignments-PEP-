int t7 = employees.stream()
        .map(e -> e.salary)
        .reduce(0, Integer::sum);
