package org.example.stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.example.model.Employee;
import org.example.model.LogEntry;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class UserStream {
    private static final Logger logger = LoggerFactory.getLogger(UserStream.class);
    public static Map<String, Integer> getUserIdWithDataSizeDownloaded(List<LogEntry> configList) {

        logger.info("Filter log entries for DOWNLOAD action");
        return configList.stream().filter(entry -> entry.getAction().equals("DOWNLOAD")).
                sorted(Comparator.comparing(LogEntry::getDataSize).reversed()).
                collect(Collectors.groupingBy(LogEntry::getUserId, LinkedHashMap::new, Collectors.mapping(LogEntry::getDataSize, Collectors.summingInt(Integer::intValue))));
    }

    //    Write a function using the Stream API to:
    //
    //    Group employees by their department.
    //    Find the average salary for each department.
    //    Find the youngest employee in each department.
    //    Identify all employees directly reporting to a specific manager.
    //    Return the results in a way that is efficient for lookup.
    public static Map<String, Double> getEmployeeByDepartment(List<Employee> employees) {

        logger.info("Group employees by their department");
        logger.info("Find the average salary for each department");
        logger.info("Find the youngest employee in each department");
        logger.info("Identify all employees directly reporting to a specific manager");
        logger.info("Return the results in a way that is efficient for lookup");

        return employees.stream().filter(emp -> emp.getManager().isPresent()).sorted(Comparator.comparing(Employee::getAge))
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));

    }
}
