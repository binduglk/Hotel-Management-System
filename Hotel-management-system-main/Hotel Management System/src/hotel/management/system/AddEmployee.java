
package hotel.management.system;


import java.awt.EventQueue;


import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;



public class AddEmployee extends JFrame implements ActionListener {

              JTextField tfname , tfage , tfsalary , tfphone ,tfemail ,tfaadhar;
              JRadioButton rbmale , rbfemale ;
              JLabel lblname ,lblage ,lblgender , lbljob ,lblsalary , lblphone ,lblemail , lblaadhar ;
              JComboBox cbjob ;
              JButton submit;
              
    AddEmployee(){
        setLayout(null);
        
         lblname = new JLabel("NAME");
            lblname.setFont(new Font("Tahoma", Font.PLAIN, 17));
            lblname.setBounds(60, 30, 120, 30);
            add(lblname);
            
             tfname = new JTextField();
            tfname.setBounds(200, 30, 150, 30);
            add(tfname);
            
            
             lblage = new JLabel("AGE");
            lblage.setFont(new Font("Tahoma", Font.PLAIN, 17));
            lblage.setBounds(60, 80, 120, 30);
            add(lblage);
            
             tfage = new JTextField();
            tfage.setBounds(200, 80, 150, 30);
            add(tfage);
            
            
             lblgender = new JLabel("GENDER");
            lblgender.setFont(new Font("Tahoma", Font.PLAIN, 17));
            lblgender.setBounds(60, 130, 120, 30);
            add(lblgender);
            
            
             rbmale = new JRadioButton("Male");
            rbmale.setBackground(Color.WHITE);
            rbmale.setBounds(200, 130, 70, 30);
            rbmale.setFont(new Font("Tahoma", Font.PLAIN, 14));
            add(rbmale);
	
             rbfemale = new JRadioButton("Female");
            rbfemale.setBackground(Color.WHITE);
            rbfemale.setBounds(280, 130, 70, 30);
            rbfemale.setFont(new Font("Tahoma", Font.PLAIN, 14));
            add(rbfemale);
            
            
            ButtonGroup bg = new ButtonGroup();
            bg.add(rbmale);
            bg.add(rbfemale);
            
             lbljob = new JLabel("JOB");
            lbljob.setFont(new Font("Tahoma", Font.PLAIN, 17));
            lbljob.setBounds(60, 180, 120, 30);
            add(lbljob);
            
            String course[] = {"Front Desk Clerks","Porters","Housekeeping","Kitchen Staff","Room Service","Waiter/Waitress","Manager","Accountant","Chef"};
            cbjob = new JComboBox(course);
            cbjob.setBackground(Color.WHITE);
            cbjob.setBounds(200,180,150,30);
            add(cbjob);
            
             lblsalary = new JLabel("SALARY");
            lblsalary.setFont(new Font("Tahoma", Font.PLAIN, 17));
            lblsalary.setBounds(60, 230, 120, 30);
            add(lblsalary);
            
             tfsalary = new JTextField();
            tfsalary.setBounds(200, 230, 150, 30);
            add(tfsalary);
            
            
             lblphone = new JLabel("PHONE");
            lblphone.setFont(new Font("Tahoma", Font.PLAIN, 17));
            lblphone.setBounds(60, 280, 120, 30);
            add(lblphone);
            
             tfphone = new JTextField();
            tfphone.setBounds(200, 280, 150, 30);
            add(tfphone);
            
            
             lblemail = new JLabel("EMAIL");
            lblemail.setFont(new Font("Tahoma", Font.PLAIN, 17));
            lblemail.setBounds(60, 330, 120, 30);
            add(lblemail);
            
             tfemail = new JTextField();
            tfemail.setBounds(200, 330, 150, 30);
            add(tfemail);
            
            
            lblaadhar = new JLabel("AADHAR");
            lblaadhar.setFont(new Font("Tahoma", Font.PLAIN, 17));
            lblaadhar.setBounds(60, 380, 120, 30);
            add(lblaadhar);
            
             tfaadhar = new JTextField();
            tfaadhar.setBounds(200, 380, 150, 30);
            add(tfaadhar);
            
            
              submit = new JButton("SUBMIT");
            submit.setBounds(200, 430, 150, 30);
            submit.setBackground(Color.BLACK);
            submit.setForeground(Color.WHITE);
            submit.addActionListener(this);
            add(submit);
            
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/tenth.jpg"));
        Image i2 = i1.getImage().getScaledInstance(450,450,Image.SCALE_DEFAULT);
        ImageIcon i3 =  new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(390,60,450,370);
        add(image);
        
      
        
        
            
         
            
        getContentPane().setBackground(Color.WHITE);
        setBounds(250, 70, 950, 540);
        
        
            
        setVisible(true);    
        
        
        
        
    }
    
    
    
    
   
                public void actionPerformed(ActionEvent ae){
                    String name = tfname.getText();
                    String age = tfage.getText();
                    String salary = tfsalary.getText();
                    String phone = tfphone.getText();
                    String aadhar = tfaadhar.getText();
                    String email = tfemail.getText();
                   
                    String gender = null;
                    if(rbmale.isSelected()){
                        gender = "Male";
                    
                    }else if(rbfemale.isSelected()){
                        gender = "Female";
                    }
                    
                    
                            
                    String job = (String)cbjob.getSelectedItem();
                    
                    try {
                        Conn conn = new Conn();
                        String query="insert into employee values('"+name+"','"+age+"','"+gender+"','"+job+"','"+salary+"','"+phone+"','"+email+"','"+aadhar+"')";
                        
                        conn.s.executeUpdate(query);
                        JOptionPane.showMessageDialog(null,"Employee Added successfully");
                        setVisible(false);
                    
                    } catch (Exception e) {
                        e.printStackTrace();
        	    }
		}
            
                    
                    
                    
                    
                    
    public static void main(String[] args) {
        new AddEmployee() ;
    }
    
    
}
