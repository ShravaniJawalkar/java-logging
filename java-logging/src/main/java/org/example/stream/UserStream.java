package org.example.stream;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;
import org.apache.logging.log4j.core.config.Configurator;
import org.example.model.Employee;
import org.example.model.LogEntry;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class UserStream {
    private static final Logger logger = LogManager.getLogger(UserStream.class);

    public static Map<String, Integer> getUserIdWithDataSizeDownloaded(List<LogEntry> configList) {
        Configurator.setLevel(UserStream.class.getName(), Level.DEBUG);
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
            ThreadContext.put("operation", "getEmployeeByDepartment");

            logger.info("Starting processing of employees");
        ThreadContext.clearMap();
        return employees.stream().filter(emp -> emp.getManager().isPresent()).sorted(Comparator.comparing(Employee::getAge))
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));

    }
}
