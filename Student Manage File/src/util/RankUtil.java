package util ;
import model.Student;
import repository.DataStore;
import java.util.* ;
public class RankUtil {
    public static void updateRanks(){
        // naturally it gives ascending , here we are using reverse for descending
        DataStore.students.sort(Comparator.comparingInt(Student::getMarks).reversed());
        int rank = 1 ;
        for(int i =0 ; i<DataStore.students.size() ; i++ ){
            if(i>0 && DataStore.students.get(i).getMarks()< DataStore.students.get(i-1).getMarks()){
                rank = i+1 ;
            }
            DataStore.students.get(i).setRank(rank);
        }
    }
}