package service;

import model.Student;
import model.Address;
import model.ClassRoom;
import repository.DataStore;

import java.util.*;
import java.util.stream.Collectors;

public class QueryService {

    public List<Student> findStudentsByPincode(String pincode) {
        Set<Integer> ids = DataStore.addresses.stream()
                .filter(a -> a.getPincode().equals(pincode))
                .map(Address::getStudentId)
                .collect(Collectors.toSet());
        return DataStore.students.stream()
                .filter(s -> ids.contains(s.getId()))
                .collect(Collectors.toList());
    }

    public List<Student> findStudentsByCity(String city) {
        Set<Integer> ids = DataStore.addresses.stream()
                .filter(a -> a.getCity().equalsIgnoreCase(city))
                .map(Address::getStudentId)
                .collect(Collectors.toSet());
        return DataStore.students.stream()
                .filter(s -> ids.contains(s.getId()))
                .collect(Collectors.toList());
    }

    public List<Student> findStudentsByClass(String className) {
        Optional<ClassRoom> c = DataStore.classes.stream()
                .filter(cl -> cl.getName().equalsIgnoreCase(className))
                .findFirst();
        if (c.isEmpty()) return Collections.emptyList();
        return DataStore.students.stream()
                .filter(s -> s.getClassId() == c.get().getId())
                .collect(Collectors.toList());
    }

    public List<Student> getPassedStudents() {
        return DataStore.students.stream()
                .filter(s -> s.getStatus().equals("Pass"))
                .collect(Collectors.toList());
    }

    public List<Student> getFailedStudents() {
        return DataStore.students.stream()
                .filter(s -> s.getStatus().equals("Fail"))
                .collect(Collectors.toList());
    }
}
