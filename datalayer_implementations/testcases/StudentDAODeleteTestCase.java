import java.util.*;
import java.io.*;
import com.school.dl.dao.interfaces.*;
import com.school.dl.dto.interfaces.*;
import com.school.dl.exceptions.*;
import com.school.dl.dao.*;
import com.school.dl.dto.*;

class StudentDAODeleteTestCase
{
public static void main(String args[])
{
if(args.length!=1)
{
System.out.println("Pass roll number ");
return;
}
int rollNumber=Integer.parseInt(args[0]);
try
{
StudentDAOInterface studentDAOInterface;
studentDAOInterface=new StudentDAO();
studentDAOInterface.deleteByRollNumber(rollNumber);
System.out.println("Student Deleted");
}catch(DLException dlException)
{
System.out.println(dlException);
}
}
}