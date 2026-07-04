package com.school.dl.dao;
import com.school.dl.dao.interfaces.*;
import com.school.dl.dto.interfaces.*;
import com.school.dl.exceptions.*;
import com.school.dl.dto.*;
import java.util.*;
import java.sql.*;
import java.io.*;

public class StudentDAO implements StudentDAOInterface
{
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
Connection connection=DAOConnection.getConnection();

PreparedStatement preparedStatement=connection.prepareStatement("insert into stud (name,gender) values (?,?)",Statement.RETURN_GENERATED_KEYS);
preparedStatement.setString(1,name);
preparedStatement.setString(2,gender+"");
preparedStatement.executeUpdate();
ResultSet resultSet;
resultSet=preparedStatement.getGeneratedKeys();
resultSet.next();
int generatedRollNumber=resultSet.getInt(1);
studentDTOInterface.setRollNumber(generatedRollNumber);
resultSet.close();
preparedStatement.close();
connection.close();
}catch(SQLException sql)
{
sql.printStackTrace();
System.out.println(sql);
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
Connection connection=DAOConnection.getConnection();
PreparedStatement preparedStatement=connection.prepareStatement("select count(*) as cnt from stud where rollNumber=?");
preparedStatement.setInt(1,rollNumber);
ResultSet resultSet=preparedStatement.executeQuery();
resultSet.next();
int rowCount=resultSet.getInt("cnt");
resultSet.close();
preparedStatement.close();
if(rowCount==0)
{
connection.close();
throw new DLException("Invalid roll number :"+rollNumber);
}
preparedStatement=connection.prepareStatement("update stud set name=?,gender=? where rollNumber=?");
preparedStatement.setString(1,name);
preparedStatement.setString(2,String.valueOf(gender));
preparedStatement.setInt(3,rollNumber);
preparedStatement.executeUpdate();
preparedStatement.close();
connection.close();
}catch(SQLException sqlException)
{
sqlException.printStackTrace();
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
Connection connection=DAOConnection.getConnection();
PreparedStatement preparedStatement=connection.prepareStatement("select count(*) as cnt from stud where rollNumber=?");
preparedStatement.setInt(1,rollNumber);
ResultSet resultSet=preparedStatement.executeQuery();
resultSet.next();
int rowCount=resultSet.getInt("cnt");
resultSet.close();
preparedStatement.close();
if(rowCount==0)
{
connection.close();
throw new DLException("Invalid roll number :"+rollNumber);
}

preparedStatement=connection.prepareStatement("delete from stud where rollNumber=?");
preparedStatement.setInt(1,rollNumber);
preparedStatement.executeUpdate();

preparedStatement.close();
connection.close();
}catch(SQLException sql)
{
sql.printStackTrace();
}
}
public StudentDTOInterface getByRollNumber(int rollNumber)throws DLException
{
if(rollNumber<=0)
{
throw new DLException("Invalid roll Number");
}
StudentDTOInterface studentDTOInterface;
try
{
Connection connection=DAOConnection.getConnection();
PreparedStatement preparedStatement=connection.prepareStatement("select count(*) as cnt from stud where rollNumber=?");
preparedStatement.setInt(1,rollNumber);
ResultSet resultSet=preparedStatement.executeQuery();
resultSet.next();
int rowCount=resultSet.getInt("cnt");
preparedStatement.close();
resultSet.close();
if(rowCount==0)
{
connection.close();
throw new DLException("Invalid roll number :"+rollNumber);
}

preparedStatement =connection.prepareStatement("select name,gender from stud where rollNumber=?");
preparedStatement.setInt(1,rollNumber);
resultSet=preparedStatement.executeQuery();
resultSet.next();
studentDTOInterface=new StudentDTO(resultSet.getInt("rollNumber"),resultSet.getString("name").trim(),resultSet.getString("gender").charAt(0));
resultSet.close();
preparedStatement.close();
connection.close();
}catch(SQLException sqlException)
{
throw new DLException(sqlException.getMessage());
}
return studentDTOInterface;
}
public List<StudentDTOInterface> getAll()throws DLException
{
List<StudentDTOInterface>students;
students=new ArrayList<StudentDTOInterface>();
StudentDTOInterface studentDTOInterface;
try
{
Connection connection=DAOConnection.getConnection();
Statement statement=connection.createStatement();
ResultSet resultSet=statement.executeQuery("select *from stud");
int generatedRollNumber;
String name;
char gender;
while(resultSet.next())
{
generatedRollNumber=resultSet.getInt(1);
name=resultSet.getString(2).trim();
gender=resultSet.getString(3).charAt(0);
studentDTOInterface=new StudentDTO(generatedRollNumber,name,gender);
students.add(studentDTOInterface);
}
resultSet.close();
statement.close();
connection.close();
}catch(SQLException sqlException)
{
sqlException.printStackTrace();
}
return students;
}
}