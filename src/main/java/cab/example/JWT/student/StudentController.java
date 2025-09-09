package cab.example.JWT.student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@RestController
@RequestMapping("/api/v1/student")
public class StudentController {
   private static final List<Student> studentList= Arrays.asList(
           new Student(1, " Vattety"),
           new Student(2, " Phary"),
           new Student(3, " Nita")
    );


    @GetMapping("/{studentId}")
    public  Student  GetStudentList(@PathVariable("studentId") Integer stuId){

        return  studentList.stream()
                .filter(student -> stuId.equals(student.getStuId()))
                . findFirst()
                .orElseThrow(()-> new IllegalStateException("Student"+ stuId + " does not exit " ));

    }







}
