package com.school.pl.modal; 
import com.school.dl.exceptions.*; 
import java.util.*; 
import com.school.dl.dao.interfaces.*; 
import com.school.dl.dto.interfaces.*; 
import com.school.dl.dao.*; 
import com.school.dl.dto.*; 
import com.school.pl.pojo.*; 
import javax.swing.table.*; 
//import java.awt.*; 
import javax.swing.*; 
public class StudentTableModal extends AbstractTableModel 
{ 
private List<Student> studentsList; 
private Map<Integer,Student> studentsMap;
public String[] columnNames={"serial number","Roll Number","Name"};
public Class [] columnClass={Integer.class,Integer.class,String.class};
public StudentTableModal() 
{ 
populateDataStructure(); 
}
public int getRowCount()
{
return this.studentsList.size();
}
public int getColumnCount()
{
return 3;
}
public boolean isCellEditable(int rowIndex,int columnIndex)
{
return false;
}
public String getColumnName(int columnIndex)
{
return columnNames[columnIndex];
}
public Class getColumnClass(int columnIndex)
{
return columnClass[columnIndex];
}
public Object getValueAt(int rowIndex,int columnIndex)
{
if(columnIndex==0) return new Integer(rowIndex+1);//1st column is sno.
Student student=this.studentsList.get(rowIndex);
if(columnIndex==1) return new Integer(student.getRollNumber());
return student.getName();
}
public void setValueAt(Object object,int rowIndex,int columnIndex)
{
// In our case this method will never get called, because
// none of the cells are editable
}
public void updateStudent(Student Student)
{
}
public void removeStudent(int rollNumber)
{

}
public void addStudent(Student student)
{
}
public int searchStudentByRollNumber(int rollNumber)
{
Student student=this.studentsMap.get(rollNumber);
if(student!=null)
{
return this.studentsList.indexOf(student);
}
else
{
return -1;
}
}
public int searchStudentByPartialName(String namePart)
{
int idx=0;
for(Student student :this.studentsList)
{
if(student.getName().toUpperCase().startsWith(namePart.toUpperCase()))
{
return idx;
}
idx++;
}
return -1;
}
private void populateDataStructure()
{
Student student;
StudentDAOInterface studentDAOInterface;
studentDAOInterface=new StudentDAO();
List<StudentDTOInterface> list=null;
try
{
list=studentDAOInterface.getAll();
}catch(DLException dlException)
{
System.out.println("Unable to process,contact administrator");
System.exit(1);
}
this.studentsList=new ArrayList<>();
this.studentsMap=new HashMap<>();
String gender;
for(StudentDTOInterface studentDTOInterface:list)
{
gender=(studentDTOInterface.getGender()=='M')?"Male":"Female";
student=new Student(studentDTOInterface.getRollNumber(),studentDTOInterface.getName(),gender);
this.studentsList.add(student);
this.studentsMap.put(student.getRollNumber(),student);
Collections.sort(this.studentsList,(left,right)->
{
return left.getName().compareToIgnoreCase(right.getName());
});
}//for
}//populte
}
