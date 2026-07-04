package com.school.dl.dao;
import java.sql.*;
public class DAOConnection
{
public DAOConnection(){}
public static Connection getConnection()
{
try
{
Class.forName("com.mysql.cj.jdbc.Driver");
return DriverManager.getConnection("jdbc:mysql://localhost:3306/javaeg_db_1","javaeg","java");
}catch(ClassNotFoundException cnfe)
{
System.out.println(cnfe);
cnfe.printStackTrace();
System.exit(1);
}
catch(SQLException sql)
{
System.out.println(sql);
System.exit(1);
}
return null;
}
}