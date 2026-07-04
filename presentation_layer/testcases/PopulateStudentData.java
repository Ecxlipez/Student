import java.io.*;
import com.school.application.pl.pojo.*;
import com.school.dl.dao.interfaces.*;
import com.school.dl.dto.interfaces.*;
import com.school.dl.dao.*;
import com.school.dl.dto.*;
import com.tm.io.*;
class PopulateStudentData
{
public static void main(String gg[])
{
try
{
File file =new File("data.txt");
RandomAccessFile raf=new RandomAccessFile(file,"rw");
StudentDTOInterface studentDTOInterface;
StudentDAOInterface studentDAOInterface;
studentDAOInterface=new StudentDAO();
String line;
String splits[];
String name;
char gender;
while(raf.getFilePointer()<raf.length())
{
studentDTOInterface=new StudentDTO();
line=raf.readLine();
splits=line.split(",");
name=splits[0];
gender=splits[1].charAt(0);
studentDTOInterface.setRollNumber(0);
studentDTOInterface.setName(name);
studentDTOInterface.setGender(gender);
studentDAOInterface.add(studentDTOInterface);
}
raf.close();
}catch(Exception exception)
{
System.out.println(exception);
}
}
}