/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.*;

public class ManagerInfo extends JFrame implements ActionListener{
JTable table;
JButton back;
 
ManagerInfo() {
getContentPane().setBackground(Color.WHITE);
setLayout(null);


JLabel i1=new JLabel("name");
i1.setBounds(40,10,100,20);
add(i1);

JLabel i2=new JLabel("age");
i2.setBounds(170,10,100,20);
add(i2);

JLabel i3=new JLabel("gender");
i3.setBounds(290,10,100,20);
add(i3);

JLabel i4=new JLabel("job");
i4.setBounds(400,10,100,20);
add(i4);

JLabel i5=new JLabel("salary");
i5.setBounds(540,10,100,20);
add(i5);

JLabel i6=new JLabel("phone");
i6.setBounds(670,10,100,20);
add(i6);

JLabel i7=new JLabel("email");
i7.setBounds(790,10,100,20);
add(i7);

JLabel i8=new JLabel("aadhar");
i8.setBounds(910,10,100,20);
add(i8);

table=new JTable();
table.setBounds(0,40,1000,400);
add(table);

try{
Conn c = new Conn();
ResultSet rs = c.s.executeQuery("select * from employee where job='Manager'");
table.setModel(DbUtils.resultSetToTableModel(rs));
}catch(Exception e){
e.printStackTrace();
}

back = new JButton("back");
back.setBackground(Color.BLACK);
back.setForeground(Color.WHITE);
back.addActionListener(this);
back.setBounds(420,500,120,30);
add(back);

setBounds(100,50,1000,600);
setVisible(true);
}

public void actionPerformed(ActionEvent ae) {
 setVisible(false);
new Reception();
}
public static void main(String[] args){
new ManagerInfo();
}
}



