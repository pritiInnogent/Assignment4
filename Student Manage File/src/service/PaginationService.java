package service;

import model.Student;
import repository.DataStore;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


import model.Student;
import repository.DataStore;

import java.util.*;
import java.util.stream.Collectors;

public class PaginationService {

    public List<Student> getStudents(int page, int size, String orderBy) {
        // Calculate start and end indexes
        int start = (page - 1) * size;
        int end = Math.min(start + size, DataStore.students.size());

        // If page is invalid
        if (start >= DataStore.students.size()) {
            return Collections.emptyList();
        }

        // Sort based on orderBy
        List<Student> sorted = new ArrayList<>(DataStore.students);
        if (orderBy.equalsIgnoreCase("name")) {
            sorted.sort(Comparator.comparing(Student::getName));
        } else if (orderBy.equalsIgnoreCase("marks")) {
            sorted.sort(Comparator.comparingInt(Student::getMarks).reversed()); // highest marks first
        }

        // Return sublist as per pagination
        return sorted.subList(start, end);
    }
}

