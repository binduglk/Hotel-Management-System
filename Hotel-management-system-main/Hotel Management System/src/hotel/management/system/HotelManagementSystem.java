package hotel.management.system;



import java.awt.*;
import javax.swing.*;
import java.awt.event.*;


public  class HotelManagementSystem extends JFrame implements ActionListener {


        
       HotelManagementSystem() {
		
           //     setSize(1366,565);          
              //  setLayout(null);
               setBounds(100,100,1166,565);
              setLocation(100,100);

		ImageIcon i1  = new ImageIcon(ClassLoader.getSystemResource("icons/first.jpg"));
                JLabel image = new JLabel(i1);
                image.setBounds(0,0,1166,565);
                        add(image);
                        
                        JLabel text = new JLabel("Hotel Management System");
                        text.setBounds(20,430,1000,90);
                        text.setForeground(Color.WHITE);
                        text.setFont(new Font ("serif", Font.PLAIN , 50));
                        image.add(text);
                        
                        JButton next = new JButton("Next");
                        next.setBounds(950, 460, 150, 40);
                        next.setBackground(Color.WHITE);
                        next.setForeground(Color.BLACK);
                        next.addActionListener(this);

                        next.setFont(new Font ("serif", Font.PLAIN , 24));
                        image.add(next);
                        
                        
                        setVisible(true);
				
                   while(true){
                        text.setVisible(false); // lid =  j label
                    try{
                        Thread.sleep(500); //1000 = 1 second
                    }catch(Exception e){
                        e.printStackTrace();
                    }
                    text.setVisible(true);
                    try{
                        Thread.sleep(500);
                    }catch(Exception e){
                        e.printStackTrace();
                    }
                }
          
        }
        
       
       public void actionPerformed(ActionEvent ae){
                new Login().setVisible(true);
                this.setVisible(false);
                
       }
                
                
        public static void main(String[] args) {
           new HotelManagementSystem();
                			
	}
}