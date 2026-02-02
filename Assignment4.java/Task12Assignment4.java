Map<String, Map<String, Double>> t12 = employees.stream()
        .collect(Collectors.groupingBy(
                e -> e.dept,
                Collectors.collectingAndThen(
                        Collectors.toList(),
                        list -> {
                            double total = list.stream()
                                    .map(e -> e.salary)
                                    .reduce(0, Integer::sum);

                            double count = list.size();
                            double average = total / count;

                            Map<String, Double> report = new HashMap<>();
                            report.put("total", total);
                            report.put("average", average);
                            report.put("count", count);
                            return report;
                        }
                )
        ));
