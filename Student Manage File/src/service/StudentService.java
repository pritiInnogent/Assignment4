package service;

import model.Student;
import model.Address;
import model.ClassRoom;
import repository.DataStore;
import util.RankUtil;

import java.util.HashSet;
import java.util.Set;

public class StudentService {
    public void addStudent(Student student){
       if(student.getAge()>20){
           System.out.println("Student age above 20 is not allowed here ! ");
           return ;
       }
       DataStore.students.add(student);
       RankUtil.updateRanks();
    }

    public void addAddress(Address address){
        DataStore.addresses.add(address);
    }

    public void addClassRoom(ClassRoom classRoom){
        DataStore.classes.add(classRoom);
    }

    public void deleteStudent(int studentId){
        DataStore.students.removeIf(s -> s.getId() == studentId);
        DataStore.addresses.removeIf(a -> a.getStudentId() == studentId);

        // Remove class if no students left
        Set<Integer> usedClasses = new HashSet<>();
        for (Student s : DataStore.students) {
            usedClasses.add(s.getClassId());
        }
        DataStore.classes.removeIf(c -> !usedClasses.contains(c.getId()));

        RankUtil.updateRanks();
    }

}