package com.school.application.pl.ui;
import com.school.application.pl.pojo.*;
import java.util.*;
import com.school.dl.dao.interfaces.*;
import com.school.dl.dao.*;
import com.school.dl.dto.*;
import com.school.dl.dto.interfaces.*;
import com.school.dl.exceptions.*;
import com.tm.io.*;
public class StudentUI
{
private int sortedBy;
private int studentsListSortedBy;
private List<Student>studentsList;
private List<Student>rollNumberWiseStudentsList;
private Map<Integer,Student>studentsMap;
public StudentUI()
{
loadDataStructures();
}
public void loadDataStructures()
{
studentsList=new ArrayList<>();
rollNumberWiseStudentsList=new ArrayList<>();
studentsMap=new HashMap<Integer,Student>();
try
{
StudentDAOInterface studentDAOInterface;
studentDAOInterface=new StudentDAO();
List<StudentDTOInterface>students;
students=studentDAOInterface.getAll();
String gender;
Student student;
for(StudentDTOInterface studentDTOInterface:students)	
{
gender=(studentDTOInterface.getGender()=='M')?"Male":"Female";
student=new Student(studentDTOInterface.getRollNumber(),studentDTOInterface.getName(),gender);
this.studentsList.add(student);
this.rollNumberWiseStudentsList.add(student);
studentsMap.put(new Integer(student.getRollNumber()),student);
}
this.sortedBy=1;
this.studentsListSortedBy=2;
Collections.sort(this.rollNumberWiseStudentsList);
Collections.sort(this.studentsList,(left,right)->
{
int result= left.getName().compareToIgnoreCase(right.getName());
return (result!=0)?result:left.getRollNumber()-right.getRollNumber();
});

}catch(DLException dlException)
{
System.out.println("unable to fetch data " + dlException.getMessage());
System.exit(0);
}
}

public void add()
{
String name;
String gender;
int genderChoice;
while(true)
{
stdout.clearTerminal();
name=stdin.getString("Enter name :");
if(name==null||name.length()<0||name.length()>50)
{
System.out.println("Name required between (1-50) characters");
return;
}
System.out.println("1. Male");
System.out.println("2. Female");
genderChoice=stdin.getInt("Enter choice (1/2)");
if(genderChoice<1 || genderChoice>2)
{
System.out.println("Input (1/2) required");
return;
}
char yn;
while (true)
{
yn=stdin.getChar("Save (Y/N) :");
if(yn>=97 && yn<=122)
{
yn=(char)(yn-32);
}
if(yn=='Y' || yn=='N')break;
System.out.println("Invalid choice : (Y/N) required");
}
if(yn=='N')
{
while(true)
{
yn=stdin.getChar("Add another student (Y/N) :");
if(yn>=97 && yn<=122)
{
yn=(char)(yn-32);
}
if(yn=='Y' || yn=='N')break;
System.out.println("Invalid choice : (Y/N) required");
}
if(yn=='N') break;
else continue;
}//if ends
gender=(genderChoice==1)?"Male":"Female"; 
StudentDTOInterface studentDTOInterface;
studentDTOInterface = new StudentDTO();
studentDTOInterface.setRollNumber(0);
studentDTOInterface.setName(name);
studentDTOInterface.setGender(gender.charAt(0));
try
{
StudentDAOInterface studentDAOInterface;
studentDAOInterface=new StudentDAO();
studentDAOInterface.add(studentDTOInterface);
Student student=new Student(studentDTOInterface.getRollNumber(),name,gender);
studentsMap.put(new Integer(studentDTOInterface.getRollNumber()),student);
int insertAt=Collections.binarySearch(rollNumberWiseStudentsList,student);
insertAt=-(insertAt+1);
rollNumberWiseStudentsList.add(insertAt,student);
insertAt=Collections.binarySearch(studentsList,student,(left,right)->
{
int result= left.getName().compareToIgnoreCase(right.getName());
return (result!=0)?result:left.getRollNumber()-right.getRollNumber();
});
insertAt=-(insertAt+1);
studentsList.add(insertAt,student);
System.out.println("Student added with roll number : "+student.getRollNumber());
while(true)
{
yn=stdin.getChar("Add another student (Y/N) :");
if(yn>=97 && yn<=122)
{
yn=(char)(yn-32);
}
if(yn=='Y' || yn=='N')break;
System.out.println("Invalid choice : (Y/N) required");
}
if(yn=='N') break;
}catch(DLException dlException)
{
System.out.println("Unable to add "+dlException.getMessage());
break;
}
}//infinite loop ends
}//add ends
public void sortByRollNumber()
{
sortedBy=1;
}
public void sortByName()
{
if(this.sortedBy==2)return;
if(this.studentsListSortedBy==2)
{
sortedBy=2;
return;
}
Collections.sort(this.studentsList,(e1,e2)->{
int result= e1.getName().compareToIgnoreCase(e2.getName());
return (result!=0)?result:e1.getRollNumber()-e2.getRollNumber();
});
this.sortedBy=2;
this.studentsListSortedBy=2;
}
public void sortByGender()
{
if(sortedBy==3) return;
if(this.studentsListSortedBy==3)
{
sortedBy=3;
return;
}
Collections.sort(this.studentsList,(e1,e2)->{
int result= e1.getGender().compareToIgnoreCase(e2.getGender());
return (result!=0)?result:e1.getRollNumber()-e2.getRollNumber();
});
this.sortedBy=3;
this.studentsListSortedBy=3;
}
public void displayList()
{
int pageSize=5;
int sno=1;
boolean newPage=true;
int pageNumber=1;
Student student;
String choice;
int numberOfStudents=studentsList.size();
int numberOfPages=numberOfStudents/pageSize+((numberOfStudents%pageSize!=0)?1:0);
List <Student>list=(this.sortedBy==1)?rollNumberWiseStudentsList:studentsList;
if(studentsList.size()==0)
{
System.out.println(" Student List ");
System.out.println(" Page Number : "+pageNumber); 
stdout.drawLine('-',120);
System.out.println();
System.out.print("Sno");
stdout.drawChar(' ',5);
System.out.print("Roll no.");
stdout.drawChar(' ',10);
System.out.print("Name");
stdout.drawChar(' ',50);
System.out.println("Gender");
stdout.drawLine('-',120);
stdout.drawChar(' ',70);
System.out.println("No records");
stdout.drawLine('-',120);
stdin.waitForEnterKey("press enter to continue .....");
return;
}
boolean invalidChoice=false;
String oneCharOptions="NPFLX";
while (true)
{
if(newPage)
{
stdout.clearTerminal();
sno=(pageNumber-1)*pageSize+1;
System.out.println(" Student List ");
System.out.println(" Page Number : "+pageNumber); 
stdout.drawLine('-',120);
System.out.println();
System.out.print("Sno");
stdout.drawChar(' ',5);
System.out.print("Roll no.");
stdout.drawChar(' ',10);
System.out.print("Name");
stdout.drawChar(' ',60);
System.out.println("Gender");
stdout.drawLine('-',120);
newPage=false;
}
student=list.get(sno-1);
System.out.printf("%-5d",sno);
stdout.drawChar(' ',5);
System.out.printf("%-10d",student.getRollNumber());
stdout.drawChar(' ',5);
System.out.printf("%-40s",student.getName());
stdout.drawChar(' ',25);
System.out.println(student.getGender());
if(sno%pageSize==0  || sno == studentsList.size())
{
stdout.drawLine(120);
int indexOfEqualTo;
int number;
newPage=true;
//stdin.waitForEnterKey("Press ENTER to continue .... ");
System.out.println("(N)ext , (P)revious , (F)irst , (L)ast , E(x)it");
System.out.println("(page=n),(roll number=n)");
choice=stdin.getString("Enter your choice ");
choice=choice.toUpperCase().replaceAll(" ","");

if(choice.length()==0)
{
invalidChoice=true;
}
if(choice.length()==1 && oneCharOptions.indexOf(choice)==-1)
{
invalidChoice=true;
}
else
{
if(choice.length()==1)
{
if(choice.equals("N"))
{
if(pageNumber<numberOfPages)pageNumber++;
}
else if(choice.equals("P"))
{
if(pageNumber>1)pageNumber--;
}
else if(choice.equals("F"))
{
pageNumber=1;
}
else if(choice.equals("L"))
{
pageNumber=numberOfPages;
}
}
else 
{
if(choice.startsWith("ROLLNUMBER="))
{
indexOfEqualTo=choice.indexOf("=");
if(indexOfEqualTo<choice.length()-1)
{
try
{
number=Integer.parseInt(choice.substring(indexOfEqualTo+1));
if(number>0)
{
}
}catch(NumberFormatException nfe)
{
}
}
}
else if(choice.startsWith("PAGE="))
{
indexOfEqualTo=choice.indexOf("=");
if(indexOfEqualTo<choice.length()-1)
{
try
{
number=Integer.parseInt(choice.substring(indexOfEqualTo+1));
if(number>=1 && number<=numberOfPages)
{
pageNumber=number;
}
}catch(NumberFormatException nfe)
{
}
}
}
}
}
if(invalidChoice)
{
sno=sno-pageSize+1;
continue;
}
if(choice.equals("X"))break;
}
else
{
sno++;
}

}//while loop ends

}//display ends
public void delete()
{
while(true)
{
stdout.clearTerminal();
System.out.println("Student (delete) Module");
int rollNumber=stdin.getInt("Enter roll number of student you want to delete ");
if(rollNumber<=0)
{
System.out.println("Invalid Roll Number ");
return;
}
Student student=studentsMap.get(rollNumber);
char yn;
if(student==null)
{
System.out.println("students does not exists :");
while (true)
{
yn=stdin.getChar("Delete another student (Y/N) :");
if(yn>=97 && yn<=122)
{
yn=(char)(yn-32);
}
if(yn=='Y' || yn=='N')break;
System.out.println("Invalid choice : (Y/N) required");
}
if(yn=='N')return;
else continue;
}//null part ends
System.out.println("Name :"+student.getName());
System.out.println("Gender :"+student.getGender());
while (true)
{
yn=stdin.getChar("Delete student (Y/N) :");
if(yn>=97 && yn<=122)yn=(char)(yn-32);
if(yn=='Y' || yn=='N')break;
System.out.println("Invalid choice : (Y/N) required");
}
if(yn=='N')
{
yn=stdin.getChar("student Not deleted ,delete another (Y/N) :");
while(true)
{
if(yn>=97 && yn<=122)
{
yn=(char)(yn-32);
}
if(yn=='Y' || yn=='N')break;
System.out.println("Invalid choice : (Y/N) required");
}
if(yn=='N')return;
else continue;
}
try{
StudentDAOInterface studentDAOInterface=new StudentDAO();
studentDAOInterface.deleteByRollNumber(rollNumber);
studentsMap.remove(rollNumber);
int index=Collections.binarySearch(rollNumberWiseStudentsList,student);
rollNumberWiseStudentsList.remove(index);
if(this.studentsListSortedBy==2)
{
index=Collections.binarySearch(studentsList,student,(left,right)->
{
int result=left.getName().compareToIgnoreCase(right.getName());
return (result!=0)?result:left.getRollNumber()-right.getRollNumber();
});
studentsList.remove(index);
}else if(this.studentsListSortedBy==3)
{
 index=Collections.binarySearch(studentsList,student,(left,right)->
{
int result=left.getGender().compareTo(right.getGender());
return (result!=0)?result:left.getRollNumber()-right.getRollNumber();
});
studentsList.remove(index);
System.out.println("Student deleted");
}
}catch(DLException dlException)
{
System.out.println("unable to delete student "+dlException.getMessage());
}

}//while loop
}//delete
public void update()
{
while(true)
{
stdout.clearTerminal();
System.out.println("Student (edit) Module");
int rollNumber=stdin.getInt("Enter roll number of student to edit :");
if(rollNumber<=0)
{
System.out.println("Invalid roll Number");
return;
}
Student student=studentsMap.get(rollNumber);
char yn;
if(student==null)
{
System.out.println("students does not exists :");
while (true)
{
yn=stdin.getChar("Edit another student (Y/N) :");
if(yn>=97 && yn<=122)
{
yn=(char)(yn-32);
}
if(yn=='Y' || yn=='N')break;
System.out.println("Invalid choice : (Y/N) required");
}
if(yn=='N')return;
else continue;
}//null part ends
System.out.println("Name :"+student.getName());
System.out.println("Gender :"+student.getGender());
while (true)
{
yn=stdin.getChar("Edit student (Y/N) :");
if(yn>=97 && yn<=122)yn=(char)(yn-32);
if(yn=='Y' || yn=='N')break;
System.out.println("Invalid choice : (Y/N) required");
}
if(yn=='N')
{
yn=stdin.getChar("student Not updated ,update another (Y/N) :");
while(true)
{
if(yn>=97 && yn<=122)
{
yn=(char)(yn-32);
}
if(yn=='Y' || yn=='N')break;
System.out.println("Invalid choice : (Y/N) required");
}
if(yn=='N')return;
else continue;
}
//ask new data
String name;
String gender;
int genderChoice;
name=stdin.getString("Enter name :");
if(name==null||name.length()<0||name.length()>50)
{
System.out.println("Name required between (1-50) characters");
return;
}
System.out.println("1. Male");
System.out.println("2. Female");
genderChoice=stdin.getInt("Enter choice (1/2)");
if(genderChoice<1 || genderChoice>2)
{
System.out.println("Input (1/2) required");
return;
}
while (true)
{
yn=stdin.getChar("Save (Y/N) :");
if(yn>=97 && yn<=122)
{
yn=(char)(yn-32);
}
if(yn=='Y' || yn=='N')break;
System.out.println("Invalid choice : (Y/N) required");
}
if(yn=='N')
{
while(true)
{
yn=stdin.getChar("Add another student (Y/N) :");
if(yn>=97 && yn<=122)
{
yn=(char)(yn-32);
}
if(yn=='Y' || yn=='N')break;
System.out.println("Invalid choice : (Y/N) required");
}
if(yn=='N') break;
else continue;
}//if ends
boolean updated=false;
gender=(genderChoice==1)?"Male":"Female"; 
try{
StudentDAOInterface studentDAOInterface=new StudentDAO();
StudentDTOInterface studentDTOInterface=new StudentDTO();
studentDTOInterface.setRollNumber(rollNumber);
studentDTOInterface.setName(name);
studentDTOInterface.setGender(gender.charAt(0));
studentDAOInterface.update(studentDTOInterface);
updated =true;
if(studentsListSortedBy==2)
{
int index=Collections.binarySearch(studentsList,student,(e1,e2)->
{
int result=e1.getName().compareToIgnoreCase(e2.getName());
return (result!=0)?result:e1.getRollNumber()-e2.getRollNumber();
});
studentsList.remove(index);
}
else if(studentsListSortedBy==3)
{
int index=Collections.binarySearch(studentsList,student,(e1,e2)->
{
int result=e1.getGender().compareToIgnoreCase(e2.getGender());
return (result!=0)?result:e1.getRollNumber()-e2.getRollNumber();
});
studentsList.remove(index);
}
student.setName(name);
student.setGender(gender);
int insertAt;
if(studentsListSortedBy==2)
{
insertAt=Collections.binarySearch(studentsList,student,(left,right)->
{
int result= left.getName().compareToIgnoreCase(right.getName());
return (result!=0)?result:left.getRollNumber()-right.getRollNumber();
});
insertAt=-(insertAt+1);
studentsList.add(insertAt,student);
}
else if(studentsListSortedBy==3)
{
insertAt=Collections.binarySearch(studentsList,student,(left,right)->
{
int result= left.getGender().compareToIgnoreCase(right.getGender());
return (result!=0)?result:left.getRollNumber()-right.getRollNumber();
});
insertAt=-(insertAt+1);
studentsList.add(insertAt,student);
}
}catch(DLException dlException)
{
System.out.println("unable to update "+dlException.getMessage());
}
while (true)
{
yn=stdin.getChar("Student "+((updated)?"":"not")+" updated, edit another (Y/N) : ");
if(yn>=97 && yn<=122) yn=(char)(yn-32);
if(yn=='Y' || yn=='N') break;
System.out.println("Invalid choice : (Y/N) required");
}
if(yn=='N')break;
}//while loop
}//update ends
}//class ends
