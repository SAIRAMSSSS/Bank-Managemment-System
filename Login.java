import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
public class Login extends JFrame implements ActionListener{
    JButton login, clear, SignUp;
    JTextField cardTextField;
    JPasswordField pinTextField;

    Login(){
        setLayout(null);
        setTitle("AUTOMATED TELLER MACHINE");//TITLE fo the frame show above
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));//gets the image 
        Image i2 =  i1.getImage().getScaledInstance(100, 100,Image.SCALE_DEFAULT);//scaling the image
        ImageIcon i3 = new ImageIcon(i2);//making it icon
        JLabel label = new JLabel(i3);//labelling it
        label.setBounds(70, 10, 100, 100);//padding like thing
        
        add(label);//image gets added
        
       
        JLabel text = new JLabel("Welcome to ATM");
        text.setFont(new Font("Osward", Font.BOLD, 38));
        text.setBounds(200, 40, 400, 40);
        add(text);

        JLabel cardno = new JLabel("Card No.");
        cardno.setFont(new Font("Raleway", Font.BOLD, 28));
        cardno.setBounds(120, 150, 150, 30);
        add(cardno);

        cardTextField = new JTextField();
        cardTextField.setBounds(300, 150, 250, 30);
        cardTextField.setFont(new Font("Arial", Font.BOLD, 14));
        add(cardTextField);


        JLabel pin = new JLabel("PIN:");
        pin.setFont(new Font("Raleway", Font.BOLD, 28 ));
        pin.setBounds(120, 220, 250, 30);
        add(pin);

         pinTextField = new JPasswordField();
         pinTextField.setBounds(300, 220, 250, 30);
         pinTextField.setFont(new Font("Arial", Font.BOLD, 14));
        add(pinTextField);

        login = new JButton("SIGN IN");
        login.setBounds(300, 300, 100, 30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        
        add(login);


        clear = new JButton("CLEAR");
        clear.setBounds(430, 300, 100, 30);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        add(clear);

        SignUp = new JButton("SIGN UP");
        SignUp.setBounds(300, 350, 230, 30);
        SignUp.setBackground(Color.BLACK);
        SignUp.setForeground(Color.WHITE);
        SignUp.addActionListener(this);
        add(SignUp);

        
        

            
        getContentPane().setBackground(Color.WHITE);//bg color
        setSize(800,480);
        setVisible(true);
        setLocation(350,200);
        
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==clear)
        {
            cardTextField.setText("");
            pinTextField.setText("");

        } else if (ae.getSource()==login){

        }else if(ae.getSource()==SignUp){

        }
    }

    public static void main(String[] args){
        new Login();

    }
    
}
