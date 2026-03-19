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

public class Room extends JFrame implements ActionListener{
    
    JTable table;
JButton back;
 
    Room(){
    getContentPane().setBackground(Color.WHITE);
setLayout(null);

ImageIcon i1  = new ImageIcon(ClassLoader.getSystemResource("icons/eight.jpg"));
Image i2 = i1.getImage().getScaledInstance(600,600,Image.SCALE_DEFAULT);
ImageIcon i3=new ImageIcon(i2);
JLabel image = new JLabel(i3);
image.setBounds(500,0,600,600);
add(image);

JLabel l1=new JLabel("room number");
l1.setBounds(10,10,100,20);
add(l1);

JLabel l2=new JLabel("availability");
l2.setBounds(120,10,100,20);
add(l2);

JLabel l3=new JLabel("status");
l3.setBounds(230,10,100,20);
add(l3);

JLabel i4=new JLabel("price");
i4.setBounds(330,10,100,20);
add(i4);

JLabel i5=new JLabel("bed type");
i5.setBounds(410,10,100,20);
add(i5);


table=new JTable();
table.setBounds(0,40,500,400);
add(table);

try{
Conn c = new Conn();
ResultSet rs = c.s.executeQuery("select * from room");
table.setModel(DbUtils.resultSetToTableModel(rs));
}catch(Exception e){
e.printStackTrace();
}





back = new JButton("back");
back.setBackground(Color.BLACK);
back.setForeground(Color.WHITE);
back.addActionListener(this);
back.setBounds(200,500,120,30);
add(back);


setBounds(100,50,1050,600);
setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
 setVisible(false);
new Reception();
    }
    public static void main(String[] args){
        
        new Room();
    }
}
