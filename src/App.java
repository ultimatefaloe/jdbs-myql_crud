import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class App {

    public static void main(String[] args) {
        StudentRepo studentRepo = null;
        try {
            studentRepo = new StudentRepo();
            List<StudentData> students = studentRepo.listAll();
            for (StudentData s : students) {
                System.out.printf("%d %s %d %s%n", s.id, s.name, s.age, s.city);
            }

            // Optional<StudentData> s = studentRepo.getStudentById(1);
            // if (s.isPresent())
            // System.out.printf("%d %s %d %s%n", s.get().id, s.get().name, s.get().age,
            // s.get().city);

            // StudentData newStudentData = new StudentData(0, null, 0, null);
            // newStudentData.id = 23;
            // newStudentData.age = 56;
            // newStudentData.name = "Tunmise";
            // newStudentData.city = "Ibadan";

            // int row = studentRepo.delete(1);
            // if (row == 1)
            //     System.out.println("student added successfully");
            // else
            //     System.out.println("failed to add student data");

            // List<StudentData> students_2 = studentRepo.listAll();
            // for (StudentData s : students_2) {
            //     System.out.printf("%d %s %d %s%n", s.id, s.name, s.age, s.city);
            // }

        } catch (SQLException e) {
            System.err.println("Failed to retrieve student data: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (studentRepo != null) {
                try {
                    studentRepo.close();
                } catch (SQLException ignored) {
                }
            }
        }

    }
}