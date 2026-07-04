package com.school.dl.dao;
import com.school.dl.dao.interfaces.*;
import com.school.dl.dto.interfaces.*;
import com.school.dl.exceptions.*;
import com.school.dl.dto.*;
import java.util.*;
import java.io.*;

public class StudentDAO implements StudentDAOInterface
{
private static final String DATA_FILE;
private static final String AUTO_DATA_FILE;
static{
DATA_FILE="data"+File.separator+"school-student.data"; AUTO_DATA_FILE="data"+File.separator+"school-student.auto";
try
{
File dataDirectory=new File("data");
if(dataDirectory.exists())
{
if(dataDirectory.isDirectory()==false)
{
System.out.println("Application directory contains a file named as data , please delete it .");
System.out.println("Application aborted");
System.exit(1);
}
}
else
{
dataDirectory.mkdir();
}
File studentAutoIncrementDataFile;
String studentAutoIncrementDataFilePath="data"+File.separator+"school-student.auto";
studentAutoIncrementDataFile=new File(studentAutoIncrementDataFilePath);
if(studentAutoIncrementDataFile.exists()==false)
{
RandomAccessFile autoRandomAccessFile=new RandomAccessFile(studentAutoIncrementDataFile,"rw");
autoRandomAccessFile.writeBytes("0\n");
autoRandomAccessFile.close();
}
}catch(Exception exception)
{
System.out.println("Critical issue "+exception.getMessage());
System.out.println("Application aborted");
System.exit(1);
}
}
public void add(StudentDTOInterface studentDTOInterface) throws DLException
{
if(studentDTOInterface==null)
{
throw new DLException(" ");
}
int rollNumber=studentDTOInterface.getRollNumber();
if(rollNumber!=0)
{
throw new DLException("Invalid roll number "+rollNumber+" , system will alot roll number ");
}
String name=studentDTOInterface.getName();
if(name==null)
{
throw new DLException(" Invalid name "+name);
}
name=name.trim();
if(name.length()==0)
{
throw new DLException(" pass roll number ,name and gender");
}
char gender=studentDTOInterface.getGender();
if("MFmf".indexOf(gender)==-1)
{
throw new DLException(" Invalid gender "+gender);
}
if(gender=='m') gender='M';
else if(gender=='f')gender='F';
try
{
File file  = new File(DATA_FILE);
RandomAccessFile raf=new RandomAccessFile(file,"rw");
File autoDataFile=new File(AUTO_DATA_FILE);
RandomAccessFile autoRandomAccessFile=new RandomAccessFile(autoDataFile,"rw");
rollNumber=Integer.parseInt(autoRandomAccessFile.readLine());
rollNumber++;
autoRandomAccessFile.seek(0);
autoRandomAccessFile.writeBytes(rollNumber+"\n");
raf.seek(raf.length());
raf.writeBytes(rollNumber+"\n");
raf.writeBytes(name+"\n");
raf.writeBytes(gender+"\n");
raf.close();
studentDTOInterface.setRollNumber(rollNumber);
}catch(IOException ioException)
{
System.out.println("unable to add "+ioException.getMessage());
}
}
public void update(StudentDTOInterface studentDTOInterface) throws DLException
{
if(studentDTOInterface==null)
{
throw new DLException("Student required ");
}
int rollNumber=studentDTOInterface.getRollNumber();
if(rollNumber<=0)
{
throw new DLException("Invalid roll Number "+rollNumber);
}
String name=studentDTOInterface.getName();
if(name==null)
{
throw new DLException("name required ");
}
name=name.trim();
if(name.length()==0)
{
throw new DLException("Invalid name");
}
char gender=studentDTOInterface.getGender();
if("MFmf".indexOf(gender)==-1)
{
throw new DLException("Invalid gender");
}
if(gender=='m') gender='M';
else if(gender=='f')gender='F';
try
{
int vRollNumber;
String vName;
char vGender;
File file=new File(DATA_FILE);
RandomAccessFile randomAccessFile=new RandomAccessFile(file,"rw");
if(file.exists()==false)
{
throw new DLException("roll number "+rollNumber+" does not exist.");
}
if(randomAccessFile.length()==0)
{
throw new DLException("roll number "+rollNumber+" does not exist.");
}
boolean found =false;
while(randomAccessFile.getFilePointer()<randomAccessFile.length())
{
vRollNumber=Integer.parseInt(randomAccessFile.readLine());
if(rollNumber ==vRollNumber)
{
found=true;
break;
}
vName=randomAccessFile.readLine();
vGender=randomAccessFile.readLine().charAt(0);
}
if(!found)
{
throw new DLException("roll number "+rollNumber+" does not exist.");
}
File tmpFile=new File("tmp.tmp");
RandomAccessFile tmpRaf=new RandomAccessFile(tmpFile,"rw");
randomAccessFile.seek(0);
while(randomAccessFile.getFilePointer()<randomAccessFile.length())
{
vRollNumber=Integer.parseInt(randomAccessFile.readLine());
vName=randomAccessFile.readLine();
vGender=randomAccessFile.readLine().charAt(0);
if(studentDTOInterface.getRollNumber()!=vRollNumber)
{
tmpRaf.writeBytes(vRollNumber+"\n");
tmpRaf.writeBytes(vName+"\n");
tmpRaf.writeBytes(vGender+"\n");
}
else 
{
tmpRaf.writeBytes(vRollNumber+"\n");
tmpRaf.writeBytes(studentDTOInterface.getName()+"\n");
tmpRaf.writeBytes(studentDTOInterface.getGender()+"\n");
}
}
randomAccessFile.seek(0);
tmpRaf.seek(0);
while(randomAccessFile.getFilePointer()<randomAccessFile.length())
{
randomAccessFile.writeBytes(tmpRaf.readLine()+"\n");
}
randomAccessFile.setLength(tmpRaf.length());
tmpRaf.setLength(0);
tmpRaf.close();
randomAccessFile.close();
}catch(IOException ioException)
{
throw new DLException(ioException.getMessage());
}
}
public void deleteByRollNumber(int rollNumber)throws DLException
{
try
{
if(rollNumber<=0)
{
throw new DLException("Invalid roll Number "+rollNumber);
}
int vRollNumber;
String vName;
char vGender;
boolean found=false;
File file=new File(DATA_FILE);
RandomAccessFile randomAccessFile =new RandomAccessFile(file,"rw");
while(randomAccessFile.getFilePointer()<randomAccessFile.length())
{
vRollNumber=Integer.parseInt(randomAccessFile.readLine());
if(vRollNumber==rollNumber)
{
found =true;
break;
}
randomAccessFile.readLine();
randomAccessFile.readLine();
}
if(!found)
{
randomAccessFile.close();
throw new DLException("Roll Number "+rollNumber+" does not exists.");
}
File tmpFile=new File("tmp.tmp");
if(tmpFile.exists()) tmpFile.delete();
RandomAccessFile tmpRaf=new RandomAccessFile(tmpFile,"rw");
randomAccessFile.seek(0);
while(randomAccessFile.getFilePointer()<randomAccessFile.length())
{
vRollNumber=Integer.parseInt(randomAccessFile.readLine());
vName=randomAccessFile.readLine();
vGender=randomAccessFile.readLine().charAt(0);
if(vRollNumber!=rollNumber)
{
tmpRaf.writeBytes(vRollNumber+"\n");
tmpRaf.writeBytes(vName+"\n");
tmpRaf.writeBytes(vGender+"\n");
}
}
randomAccessFile.seek(0);
tmpRaf.seek(0);
while(tmpRaf.getFilePointer()<tmpRaf.length())
{
randomAccessFile.writeBytes(tmpRaf.readLine()+"\n");
}
randomAccessFile.setLength(tmpRaf.length());
tmpRaf.setLength(0);
randomAccessFile.close();
tmpRaf.close();
}catch(IOException ioException)
{
throw new DLException(ioException.getMessage());
}
}
public StudentDTOInterface getByRollNumber(int rollNumber)throws DLException
{
if(rollNumber<=0)
{
throw new DLException("Invalid roll Number");
}
try
{
File file =new File(DATA_FILE);
RandomAccessFile randomAccessFile;
randomAccessFile=new RandomAccessFile(file,"rw");
if(file.exists()==false)
{
throw new DLException("Roll number "+rollNumber+" does not exist.");
}
if(randomAccessFile.length()==0)
{
throw new DLException("Roll number "+rollNumber+" does not exist.");
}
int  vRollNumber;
String name;
char gender;
while(randomAccessFile.getFilePointer()<randomAccessFile.length())
{
vRollNumber=Integer.parseInt(randomAccessFile.readLine());
name=randomAccessFile.readLine();
gender=randomAccessFile.readLine().charAt(0);
if(rollNumber==vRollNumber)
{
StudentDTOInterface studentDTOInterface ;
studentDTOInterface=new StudentDTO();
studentDTOInterface.setRollNumber(vRollNumber);
studentDTOInterface.setName(name);
studentDTOInterface.setGender(gender);
randomAccessFile.close();
return studentDTOInterface;
}
}
randomAccessFile.close();
throw new DLException("Roll number "+rollNumber+" does not exist .");
}catch(IOException ioException)
{
throw new DLException(ioException.getMessage());
}
}
public List<StudentDTOInterface> getAll()throws DLException
{
List<StudentDTOInterface>students;
students=new ArrayList<StudentDTOInterface>();
try
{
File file=new File(DATA_FILE);
if(file.exists()==false)
{
return students;
}
RandomAccessFile randomAccessFile;
randomAccessFile=new RandomAccessFile(file,"r");
StudentDTOInterface studentDTOInterface;
while(randomAccessFile.getFilePointer()<randomAccessFile.length())
{
studentDTOInterface = new StudentDTO();
studentDTOInterface.setRollNumber(Integer.parseInt(randomAccessFile.readLine()));
studentDTOInterface.setName(randomAccessFile.readLine());
studentDTOInterface.setGender(randomAccessFile.readLine().charAt(0));
students.add(studentDTOInterface);
}
randomAccessFile.close();

}catch(IOException ioException)
{
throw new DLException (ioException.getMessage());
}
return students;
}
}