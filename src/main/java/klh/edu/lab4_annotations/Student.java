package klh.edu.lab4_annotations;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student 
{
	@Value("61")
    private int studentId;

    @Value("Chandan Rohith")
    private String name;

    private String course;
    private int year;

    @Value("Cyber Security")
    public void setCourse(String course) 
    {
        this.course = course;
    }

    @Value("2024")
    public void setYear(int year) 
    {
        this.year = year;
    }

    public void display() 
    {
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Year: " + year);
    }

}
