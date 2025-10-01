import java.util.ArrayList;

public class Student {
    ArrayList<String> students = new ArrayList<>();
    
    public void addStudent(String name) {
        students.add(name);
    }
    
    public void removeStudent(String name)throws EmptyListException {
        if(students.isEmpty()) {
        throw new EmptyListException("Cannot remove from an empty list.");
        }
        else{
        students.remove(name);
    }
    }
    
    public void displayStudents() throws EmptyListException {
        if(students.isEmpty()) {
            throw new EmptyListException("No students to display.");
        } else {
            for(String name : students) {
                System.out.println(name);
            }
        }
    }
}
