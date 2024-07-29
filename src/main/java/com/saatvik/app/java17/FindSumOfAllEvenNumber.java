package com.saatvik.app.java17;

import com.saatvik.app.model.Employee;
import com.saatvik.app.exception.SingleEmployeeInList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class FindSumOfAllEvenNumber {
    public static void main(String[] args) throws SingleEmployeeInList {
       var obj = new FindSumOfAllEvenNumber();
        var list = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        var sum = obj.getSumOfAllEvenNumber(list);
        System.out.println(sum);

        var names = List.of("Birudeo", "Dipali", "Saatvik", "Desh", "Kunal");
        var name = obj.convertToUppercaseAndJoinWithComma(names);
        System.out.println(name);

        var employees = List.of(new Employee("Birudeo", 10000),
                                new Employee("Saatvik", 20000),
                                new Employee("Dipali", 30000));

        var employee = obj.findSecondHighestSalary(employees);
        System.out.println(employee);

    }

    private Employee findSecondHighestSalary(List<Employee> employees) throws SingleEmployeeInList {
        return employees.stream()
                .sorted(Comparator.comparing(Employee::salary).reversed())
                .skip(1)
                .findFirst().orElseThrow(() -> new SingleEmployeeInList("List contains only employee"));
    }

    private  String convertToUppercaseAndJoinWithComma(List<String> names) {
        return names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.joining(","));
    }

    private  int getSumOfAllEvenNumber(List<Integer> list) {
        return list.stream().filter(num -> num % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
    }
}
