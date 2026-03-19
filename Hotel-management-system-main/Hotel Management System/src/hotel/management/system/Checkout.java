
package hotel.management.system;


import java.awt.*;
import java.util.Date;
import java.sql.*;	
import javax.swing.*;
import java.awt.event.*;

public class Checkout extends JFrame implements ActionListener {
    
    Choice ccustomer;
    JLabel lblroomnumber ,lblcheckintime ,lblcheckouttime;
    JButton checkout , back;
    
    
    
    
    Checkout(){
         getContentPane().setBackground(Color.WHITE);
         setLayout(null);

         JLabel text = new JLabel("Checkout");
		text.setFont(new Font("Tahoma", Font.PLAIN, 20));
                text.setForeground(Color.BLUE);
		text.setBounds(100, 20, 100, 30);
		add(text);
                
                
                JLabel lblid = new JLabel("Customer Id");
		lblid.setBounds(30, 80, 100, 30);
		add(lblid);
                
                
                ccustomer =new Choice();
ccustomer.setBounds(150,80, 150, 25);
add(ccustomer);




                
         
       JLabel lblroom = new JLabel("Room Number");
		lblroom.setBounds(30, 130, 100, 30);
		add(lblroom);
                
               
               lblroomnumber = new JLabel(" ");
		lblroomnumber.setBounds(150, 130, 100, 30);
		add(lblroomnumber);
                
                
                
                JLabel lblcheckin = new JLabel("Checkin Time ");
		lblcheckin.setBounds(30, 180, 100, 30);
		add(lblcheckin);
                
               
               lblcheckintime = new JLabel(" ");
		lblcheckintime.setBounds(150, 180, 100, 30);
		add(lblcheckintime);
                
                
                JLabel lblcheckout = new JLabel("Checkout Time ");
		lblcheckout.setBounds(30, 230, 100, 30);
		add(lblcheckout);
                
                Date date = new Date();
               
               lblcheckouttime = new JLabel(""+date);
		lblcheckouttime.setBounds(150, 230, 150, 30);
		add(lblcheckouttime);
                
         
                checkout = new JButton("Checkout");
checkout.setBackground(Color.BLACK);
checkout.setForeground(Color.WHITE);
checkout.setBounds(30,280,120,30);
checkout.addActionListener(this);

add(checkout);
                
                
                back = new JButton("Back");
back.setBackground(Color.BLACK);
back.setForeground(Color.WHITE);
back.setBounds(170,280,120,30);
back.addActionListener(this);

add(back);




 try{
                    Conn c = new Conn();
                    ResultSet rs = c.s.executeQuery("select * from customer");
                    while(rs.next()){
                        ccustomer.add(rs.getString("number")); 
                        lblroomnumber.setText(rs.getString("room"));
                        lblcheckintime.setText(rs.getString("checkintime"));
                    }
                }catch(Exception e){ 
                e.printStackTrace();

                }









            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/sixth.jpg"));
 Image i2 = i1.getImage().getScaledInstance(400,250,Image.SCALE_DEFAULT);
 ImageIcon i3 = new ImageIcon(i2);
 JLabel image = new JLabel(i3);
	image.setBounds(350,50, 400, 250); 
        add(image);
                
         
         setBounds(300,200,800,400);
setVisible(true);
    }
    
    
    
    public void actionPerformed(ActionEvent ae) {
    if (ae.getSource() == checkout) {
        String customerId = ccustomer.getSelectedItem();
        String roomNumber = lblroomnumber.getText();

        String deleteCustomerQuery = "DELETE FROM customer WHERE number = ?";
        String updateRoomQuery = "UPDATE room SET availability = 'Available' WHERE roomnumber = ?";

        Conn conn = null;

        try {
            conn = new Conn();
            conn.c.setAutoCommit(false); // Start transaction

            PreparedStatement ps1 = conn.c.prepareStatement(deleteCustomerQuery);
            ps1.setString(1, customerId);
            ps1.executeUpdate();

            PreparedStatement ps2 = conn.c.prepareStatement(updateRoomQuery);
            ps2.setString(1, roomNumber);
            ps2.executeUpdate();

            conn.c.commit(); // Commit both if successful

            JOptionPane.showMessageDialog(null, "Checkout completed and archived!");

            setVisible(false);
            new Reception();

        } catch (Exception e) {
            try {
                if (conn != null) conn.c.rollback(); // Rollback on error
                JOptionPane.showMessageDialog(null, "Checkout failed. Transaction rolled back.");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }
    } else {
        setVisible(false);
        new Reception();
    }
}
    
    
    
    
    
    
    
    
    
    public static void main(String[] args){
        new Checkout();
    }
}
