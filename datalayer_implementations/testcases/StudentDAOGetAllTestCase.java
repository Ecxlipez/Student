import com.school.dl.dao.*;
import com.school.dl.dto.*;
import com.school.dl.dao.interfaces.*;
import com.school.dl.dto.interfaces.*;
import com.school.dl.exceptions.*;
import java.io.*;
import java.util.*;
public class StudentDAOGetAllTestCase
{
public static void main(String args[])
{
try
{
StudentDAOInterface studentDAOInterface;
studentDAOInterface=new StudentDAO();
List <StudentDTOInterface>students;
students=studentDAOInterface.getAll();
for (StudentDTOInterface s:students)
{
System.out.println("Roll Number : "+s.getRollNumber()+" Name : "+s.getName()+" Gender : "+s.getGender());
}
}catch(DLException dlException)
{
System.out.println(dlException.getMessage());
}
}
}