package travel.management.system;

import java.awt.*;
import javax.swing.*;

public class Dashboard extends JFrame {
    
    Dashboard(){
        // Set the size of the JFrame
 setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        // Get the content pane of the frame
      
        
        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(new Color(0, 0,102 ));
        p1.setBounds(0,0,1600,65); // Adjusted size for the top bar
        add(p1);
        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBackground(new Color(0, 102,0 ));
        p2.setBounds(0,0,1600,65); // Adjusted size for the top bar
        add(p2);
       
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/dashboard.png"));
        Image i2 = i1.getImage().getScaledInstance(70, 70, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel icon = new JLabel(i3);
        icon.setBounds(5, 0, 70, 70);
        p1.add(icon);
       
        JLabel heading = new JLabel("Dashboard");
        heading.setBounds(80, 10, 300, 40);
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Tahoma", Font.BOLD, 30));
        p1.add(heading);
        
        JPanel p3 = new JPanel();
        p3.setLayout(null);
        p3.setBackground(new Color(102,0,0 ));
        p3.setBounds(0,65,300,900); // Adjusted size for the top bar
        add(p3);
        
        // Adjust visibility to be set after all components are added
        setVisible(true);
    }
    
    
    public static void main(String[] args){
        new Dashboard();
    }
}
