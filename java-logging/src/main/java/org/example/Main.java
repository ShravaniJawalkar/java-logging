package org.example;

import org.example.model.Employee;
import org.example.model.LogEntry;
import org.example.stream.UserStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        List<LogEntry> logEntries = List.of(
                new LogEntry("2023-08-30T10:00:00", "user1", "DOWNLOAD", 200),
                new LogEntry("2023-08-30T10:05:00", "user2", "DOWNLOAD", 2048),
                new LogEntry("2023-08-30T10:10:00", "user1", "DOWNLOAD", 1024),
                new LogEntry("2023-08-30T10:15:00", "user3", "DOWNLOAD", 1000),
                new LogEntry("2023-08-30T10:15:00", "user2", "DOWNLOAD", 100)
        );

        Map<String, Integer> map = UserStream.getUserIdWithDataSizeDownloaded(logEntries);
        String s = map.entrySet().stream()
                .map(e -> e.getKey() + "=" + e.getValue())
                .collect(Collectors.joining(", "));
        logger.info(s);
        try {
            Thread.sleep(300000);
        } catch (Exception e) {
            logger.error("Error", e);
        }

        //  Employee manager = new Employee("Bob", 45, "Engineering", 90000, null);
        List<Employee> employees = List.of(
                new Employee("Alice", 30, "Engineering", 70000, "Bob"),
                new Employee("Charlie", 25, "Engineering", 60000, "Bob"),
                new Employee("David", 35, "HR", 50000, null),
                new Employee("Eve", 40, "HR", 80000, "David"),
                new Employee("Frank", 28, "Engineering", 65000, "Bob")
        );

        Map<String, Double> mapList = UserStream.getEmployeeByDepartment(employees);

        String sm = mapList.entrySet().stream().map(e -> e.getKey() + "=" + e.getValue()).collect(Collectors.joining(", "));
        logger.info(sm);
    }


}

