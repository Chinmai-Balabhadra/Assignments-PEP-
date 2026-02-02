double t8 = employees.stream()
        .map(e -> e.salary)
        .reduce(0, Integer::sum) / (double) employees.stream().count();
