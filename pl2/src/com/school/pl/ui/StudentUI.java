package com.school.pl.ui;
import com.school.pl.modal.*;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.*;
import java.awt.event.*;
import java.awt.*;
public class StudentUI extends JFrame
{
StudentTableModal studentTableModal;
private Container container;
private JScrollPane scrollPane;
private JTable table;
private JPanel searchInPanel;
private JComboBox searchInComboBox;
private JLabel searchInLabel,searchLabel;
private JTextField searchInTextField;
private JButton searchButton;
private Color searchInFoundStateColor;
private Color searchInNotFoundStateColor;
public StudentUI()
{
super("Student Managment");
this.studentTableModal= new StudentTableModal();
this.container=this.getContentPane();
searchInPanel=new JPanel(new FlowLayout());
searchInLabel=new JLabel("Search In");
searchLabel=new JLabel("Search");
searchInTextField=new JTextField(20);
searchButton=new JButton("search");
searchInComboBox=new JComboBox();
searchInComboBox.addItem("name");
searchInComboBox.addItem("roll number");
searchInPanel.add(searchInLabel);
searchInPanel.add(searchInComboBox);
searchInPanel.add(searchLabel);
searchInPanel.add(searchInTextField);
searchInPanel.add(searchButton);
this.table=new JTable(studentTableModal);
this.setComponentsAppearance();

this.scrollPane=new JScrollPane(table,ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
this.container.setLayout(new BorderLayout());
this.container.add(scrollPane,BorderLayout.CENTER);
this.container.add(searchInPanel,BorderLayout.NORTH);
setWindowAppearance();
addEventListeners();
setVisible(true);
}
public void addEventListeners()
{
this.searchInTextField.getDocument().addDocumentListener(new DocumentListener()
{
public void searchTextChanged()
{

String searchWhat=StudentUI.this.searchInTextField.getText().trim();
if(searchInComboBox.getSelectedIndex()==0)
{
String namePart=searchWhat;
int rowIndex=StudentUI.this.studentTableModal.searchStudentByPartialName(namePart);
if(rowIndex==-1)
{
StudentUI.this.searchInTextField.setForeground(StudentUI.this.searchInNotFoundStateColor);
}
else
{
StudentUI.this.table.setRowSelectionInterval(rowIndex,rowIndex);
StudentUI.this.table.scrollRectToVisible(table.getCellRect(rowIndex,0,true));
StudentUI.this.searchInTextField.setForeground(StudentUI.this.searchInFoundStateColor);
}
}
}
public void removeUpdate(DocumentEvent ev)
{
searchTextChanged();
}
public void insertUpdate(DocumentEvent ev)
{
searchTextChanged();
}

public void changedUpdate(DocumentEvent ev)
{
searchTextChanged();
}
});

this.searchButton.addActionListener(new ActionListener()
{
public void actionPerformed(ActionEvent ev)
{
String searchWhat=StudentUI.this.searchInTextField.getText().trim();
if(searchWhat.length()==0) return;
if(searchInComboBox.getSelectedIndex()==0)//name
{
String namePart=searchWhat;
int rowIndex=StudentUI.this.studentTableModal.searchStudentByPartialName(namePart);
if(rowIndex==-1)
{
StudentUI.this.searchInTextField.setForeground(StudentUI.this.searchInNotFoundStateColor);
}
else
{
//argument me bataya ki kha se leke kha tak ka select karna hai
StudentUI.this.table.setRowSelectionInterval(rowIndex,rowIndex);
StudentUI.this.table.scrollRectToVisible(table.getCellRect(rowIndex,0,true));
StudentUI.this.searchInTextField.setForeground(StudentUI.this.searchInFoundStateColor);
}
}//if
else  if(searchInComboBox.getSelectedIndex()==1)//roll
{
int rollNumber=Integer.parseInt(searchWhat);
int rowIndex=StudentUI.this.studentTableModal.searchStudentByRollNumber(rollNumber);
if(rowIndex==-1)
{
StudentUI.this.searchInTextField.setForeground(StudentUI.this.searchInNotFoundStateColor);
}
else 
{
StudentUI.this.table.setRowSelectionInterval(rowIndex,rowIndex);
StudentUI.this.table.scrollRectToVisible(table.getCellRect(rowIndex,0,true));
StudentUI.this.searchInTextField.setForeground(StudentUI.this.searchInFoundStateColor);
}
}

}
});
}
private void setWindowAppearance()
{
Dimension dimension=Toolkit.getDefaultToolkit().getScreenSize();
int width,height;
height=800;
width=600;
setSize(width,height);
int x,y;
x=dimension.width/2-width/2;
y=dimension.height/2-height/2;
setSize(width,height);
setLocation(x,y);
setDefaultCloseOperation(DISPOSE_ON_CLOSE);
}
private void setComponentsAppearance()
{
Font tableFont=new Font("Times New Roman",Font.PLAIN,24);
Font searchPanelFont=new Font("Times New Roman",Font.PLAIN,24);
this.table.setRowHeight(28);
this.table.setFont(tableFont);

//jtable ke column ka title bada and bold karne ke liye 
this.table.getTableHeader().setFont(new Font("Times New Roman",Font.BOLD,26));

//column ki width set karne ke liye
this.table.getColumnModel().getColumn(0).setPreferredWidth(100);
this.table.getColumnModel().getColumn(1).setPreferredWidth(100);
this.table.getColumnModel().getColumn(2).setPreferredWidth(400);

//to not let user resize the width of column
this.table.getTableHeader().setResizingAllowed(false);
this.table.getTableHeader().setReorderingAllowed(false);
this.table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

//header me name wala title thoda left me aajaye center se 
DefaultTableCellRenderer leftRenderer;
leftRenderer=new DefaultTableCellRenderer();
leftRenderer.setHorizontalAlignment(JLabel.LEFT);
leftRenderer.setFont(searchPanelFont);
this.table.getColumnModel().getColumn(2).setHeaderRenderer(leftRenderer);
JTableHeader header = table.getTableHeader();
header.setFont(header.getFont().deriveFont(Font.BOLD));
this.searchInTextField.setFont(searchPanelFont);
this.searchButton.setFont(searchPanelFont);
this.searchInLabel.setFont(searchPanelFont);
this.searchLabel.setFont(searchPanelFont);
this.searchInComboBox.setFont(searchPanelFont);
this.searchInFoundStateColor=this.searchInTextField.getForeground();
this.searchInNotFoundStateColor=Color.red;
}
}