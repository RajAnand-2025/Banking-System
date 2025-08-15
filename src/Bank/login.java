package Bank;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import java.awt.event.*;


import javax.swing.JTextField;
public class login extends JFrame implements ActionListener{
//	instance variable
	JLabel l1,l2,l3;
	JTextField tf1;
	JPasswordField pf2;
	JButton btnlogin,btnclear,btnsignup;
	
	
	
	
	
	
	
	
	
	
//	non-param constructor
	public login() {
		setTitle("Bank Managment System");
//		To disable the layout of frame
		setLayout(null);
		
		
		
		
		
		
		l1=new JLabel("Welcome to Bank System");
		l1.setFont(new Font("Arial",Font.BOLD,35));
		l1.setBounds(200,40,530,40);
		add(l1);
		
//		for label 2
		l2=new JLabel("Enter Card No: ");
		l2.setFont(new Font("Tahuma",Font.BOLD,25));
		l2.setBounds(120,150,400,30);
		add(l2);
		
//		text field for card no
		tf1=new JTextField(20);
		tf1.setBounds(350,150,230,30);
		tf1.setFont(new Font("Tahoma",Font.BOLD,15));
		add(tf1);
		
		
//		for label 3 
		l3=new JLabel("Enter pin No: ");
		l3.setFont(new Font("Tahoma",Font.BOLD,25));
		l3.setBounds(120,250,400,30);
		add(l3);
		// password field for pin no
		pf2 = new JPasswordField(20);
		pf2.setBounds(350,250,230,30);
		pf2.setFont(new Font("Tahoma",Font.BOLD,15));
		add(pf2);
		
		
		
		
//		login button
		btnlogin=new JButton("Login");
		btnlogin.setBackground(Color.black);
		btnlogin.setForeground(Color.white);
//		clear
		btnclear=new JButton("clear");
		btnclear.setBackground(Color.black);
		btnclear.setForeground(Color.white);
		
//		sign up
		btnsignup=new JButton("Sign-up");
		btnsignup.setBackground(Color.black);
		btnsignup.setForeground(Color.white);
		
		btnlogin.setFont(new Font("Tahoma",Font.BOLD,15));
		btnlogin.setBounds(300,300,100,40);
		add(btnlogin);
		
		btnclear.setFont(new Font("Tahoma",Font.BOLD,15));
		btnclear.setBounds(400,300,100,40);
		add(btnclear);

		btnsignup.setFont(new Font("Tahoma",Font.BOLD,15));
		btnsignup.setBounds(500,300,100,40);
		add(btnsignup);
		
		btnlogin.addActionListener(this);
		btnclear.addActionListener(this);
		btnsignup.addActionListener(this);

		

		
		
		
		
		
		
		

		

		
		
		

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//	change the background color of frame	
		getContentPane().setBackground(Color.white);
		
		setVisible(true);
		setSize(800,500);
		setLocation(400,200);
		
		
		
		
		
	}
	

	public static void main(String[] args) {
		// create login class object
		login obj=new login();
		
		
		

	}
//	this method automatically called  when you click any button
	@Override
	public void actionPerformed(ActionEvent ae) {
		try {
			if(ae.getSource()==btnlogin) {
//				this is login purpose
				
				
				
			}
			else if(ae.getSource()==btnclear) {
//				this is for clear purpose
				tf1.setText("");
				pf2.setText("");
				
			}
			else if(ae.getSource()==btnsignup) {
//				this is for sign up purpose
				
				
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
}
