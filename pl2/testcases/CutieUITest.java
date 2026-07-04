import javax.swing.table.*;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;
import com.school.pl.modal.*;
public class CutieUITest extends JFrame
{
// table component
private StudentTableModal studentTableModal;
private Container container;
private JTable table;
private JScrollPane jScrollPane;
// search Panel components
private JTextField searchTextField;
private JComboBox searchInComboBox;
private JLabel searchLabel;
private JLabel searchInLabel;
private JPanel searchPanel;
private JButton searchButton;
private Color searchTextFieldFoundColor;
private Color searchTextFieldNotFoundColor;
public CutieUITest()
{
super("Student Management");
// table 
this.studentTableModal=new StudentTableModal();
this.table=new JTable(studentTableModal);
this.jScrollPane=new JScrollPane(table,ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
this.container=this.getContentPane();
this.container.setLayout(new BorderLayout());
this.container.add(jScrollPane,BorderLayout.CENTER);
// top search panel 
this.searchPanel=new JPanel();
this.searchPanel.setLayout(new FlowLayout());
this.searchInLabel=new JLabel("Search in");
this.searchInComboBox=new JComboBox();
this.searchInComboBox.addItem("Name");
this.searchInComboBox.addItem("Roll number");
this.searchLabel=new JLabel("Search");
this.searchTextField=new JTextField(20);
this.searchButton=new JButton("Search"); 
this.searchPanel.add(this.searchInLabel);
this.searchPanel.add(this.searchInComboBox);
this.searchPanel.add(this.searchLabel);
this.searchPanel.add(this.searchTextField);
this.searchPanel.add(this.searchButton);
this.container.add(this.searchPanel,BorderLayout.NORTH);
this.setComponentsAppereance();
this.setWindowAppereance();
this.addEventListeners();
this.setVisible(true);
}
private void setComponentsAppereance()
{
Font tableFont=new Font("Times New Roman",Font.PLAIN,24);
Font searchPanelFont=new Font("Times New Roman",Font.PLAIN,20);
this.table.setFont(tableFont);
this.table.setRowHeight(30);
this.table.getTableHeader().setFont(new Font("Times New Roman",Font.BOLD,24));
this.table.getTableHeader().setReorderingAllowed(false);
this.table.getTableHeader().setResizingAllowed(false);
this.table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
this.table.getColumnModel().getColumn(0).setPreferredWidth(100);
this.table.getColumnModel().getColumn(1).setPreferredWidth(100);
this.table.getColumnModel().getColumn(2).setPreferredWidth(400);
DefaultTableCellRenderer leftRenderer;
leftRenderer=new DefaultTableCellRenderer();
leftRenderer.setHorizontalAlignment(JLabel.LEFT);
leftRenderer.setFont(new Font("Times New Roman",Font.BOLD,24));
this.table.getColumnModel().getColumn(2).setCellRenderer(leftRenderer);
this.table.getTableHeader().repaint();
this.searchPanel.setFont(searchPanelFont);
this.searchInLabel.setFont(searchPanelFont);
this.searchInComboBox.setFont(searchPanelFont);
this.searchLabel.setFont(searchPanelFont);
this.searchTextField.setFont(searchPanelFont);
this.searchButton.setFont(searchPanelFont);
this.searchButton.setBackground(Color.blue);
this.searchButton.setForeground(Color.black);
this.searchTextFieldFoundColor=this.searchTextField.getForeground();
this.searchTextFieldNotFoundColor=Color.red;
}
private void setWindowAppereance()
{
Dimension dimension=Toolkit.getDefaultToolkit().getScreenSize();
int width=800;
int height=600;
setSize(width,height);
int x=(dimension.width/2)-(width/2);
int y=(dimension.height/2)-(height/2);
setLocation(x,y); 
setDefaultCloseOperation(DISPOSE_ON_CLOSE);
}
private void addEventListeners()
{
// textFieldChange event handling 
this.searchTextField.getDocument().addDocumentListener(new DocumentListener()
{
public void searchTextChanged()
{
String searchWhat=CutieUITest.this.searchTextField.getText().trim();
if(searchWhat.length()==0) return;
if(CutieUITest.this.searchInComboBox.getSelectedIndex()==0) // Name
{
String namePart=searchWhat;
int row=CutieUITest.this.studentTableModal.searchStudentByPartialName(namePart);
if(row==-1)
{
CutieUITest.this.searchTextField.setForeground(CutieUITest.this.searchTextFieldNotFoundColor);
}
else
{
CutieUITest.this.table.setRowSelectionInterval(row,row);
CutieUITest.this.table.scrollRectToVisible(CutieUITest.this.table.getCellRect(row,0,true));
CutieUITest.this.searchTextField.setForeground(CutieUITest.this.searchTextFieldFoundColor);
}
}
else if(CutieUITest.this.searchInComboBox.getSelectedIndex()==1) // roll number 
{

}
}
public void insertUpdate(DocumentEvent ev)
{
searchTextChanged();
}
public void changedUpdate(DocumentEvent ev)
{
searchTextChanged();
}
public void removeUpdate(DocumentEvent ev)
{
searchTextChanged();
}	
});
// searchButton event handler
this.searchButton.addActionListener(new ActionListener()
{
public void actionPerformed(ActionEvent ev)
{
String searchWhat=CutieUITest.this.searchTextField.getText().trim();
if(searchWhat.length()==0) return;
if(CutieUITest.this.searchInComboBox.getSelectedIndex()==0) // Name
{
String namePart=searchWhat;
int row=CutieUITest.this.studentTableModal.searchStudentByPartialName(namePart);
if(row==-1)
{
CutieUITest.this.searchTextField.setForeground(CutieUITest.this.searchTextFieldNotFoundColor);
}
else
{
CutieUITest.this.table.setRowSelectionInterval(row,row);
CutieUITest.this.table.scrollRectToVisible(CutieUITest.this.table.getCellRect(row,0,true));
CutieUITest.this.searchTextField.setForeground(CutieUITest.this.searchTextFieldFoundColor);
}
}
else if(CutieUITest.this.searchInComboBox.getSelectedIndex()==1) // roll number 
{

}
}
});
}
}



class CutieUI
{
public static void main(String gg[])
{
CutieUITest cu=new CutieUITest();
}
}