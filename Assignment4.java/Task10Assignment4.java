Map<String, Employee> t10 = employees.stream()
        .collect(Collectors.groupingBy(
                e -> e.dept,
                Collectors.collectingAndThen(
                        Collectors.maxBy(Comparator.comparingInt(e -> e.salary)),
                        Optional::get
                )
        ));
