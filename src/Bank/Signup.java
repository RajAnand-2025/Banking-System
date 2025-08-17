package Bank;
import java.awt.Color;
import java.awt.Font;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import com.toedter.calendar.JDateChooser;



public class Signup extends JFrame{
//	Instance Variable
	JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14,l15;
	JTextField tf1,tf2,tf3,tf4,tf5,tf6,tf7;
	JRadioButton r1,r2,r3,r4,r5;
	JButton b;
	JDateChooser dateChooser;
	

	
	
	Random r=new Random();//for create random no of form
	long randNum=r.nextLong()%9000+1000;
	String number=""+Math.abs(randNum);
	
	
	
	
	
//	non-param constructor
	public Signup() {
		setTitle("New Account Application Form");
		setLayout(null);
		
		l1=new JLabel("Application Form: "+number);
		l1.setFont(new Font("Railway",Font.BOLD,40));
		l1.setBounds(150,20,600,40);
		add(l1);
		
		
		l2=new JLabel("Personal Details of Customer ");
		l2.setFont(new Font("Arial",Font.BOLD,25));
		l2.setBounds(250,80,600,30);
		add(l2);
		

		l3=new JLabel("Yr Name:  ");
		l3.setFont(new Font("Arial",Font.BOLD,22));
		l3.setBounds(100,130,200,30);
		add(l3);
		tf1=new JTextField(15);
		
		tf1.setBounds(305,130,300,30);
		add(tf1);
		
		
		

		l4=new JLabel("Fathers Name:  ");
		l4.setFont(new Font("Arial",Font.BOLD,22));
		l4.setBounds(100,180,200,30);
		add(l4);
		
		tf2=new JTextField(15);
		
		tf2.setBounds(305,180,300,30);
		add(tf2);
		
		
		
		
		
		


		
		l5=new JLabel("Gender:  ");
		l5.setFont(new Font("Arial",Font.BOLD,22));
		l5.setBounds(100,230,200,30);
		add(l5);
		
		
		
		l6=new JLabel("DOB:  ");
		l6.setFont(new Font("Arial",Font.BOLD,22));
		l6.setBounds(100,280,200,30);
		add(l6);
		
		dateChooser=new JDateChooser();
		dateChooser.setBounds(305,280,200,30);
		

		
		
		
	
		
		l7=new JLabel("Email Address:  ");
		l7.setFont(new Font("Arial",Font.BOLD,22));
		l7.setBounds(100,330,200,30);
		add(l7);
		
		tf3=new JTextField(15);
		
		tf3.setBounds(305,330,300,30);
		add(tf3);

		
		
		l8=new JLabel("Marital Status:  ");
		l8.setFont(new Font("Arial",Font.BOLD,22));
		l8.setBounds(100,370,200,30);
		add(l8);

		
		
		
		l9=new JLabel("Address:  ");
		l9.setFont(new Font("Arial",Font.BOLD,22));
		l9.setBounds(100,410,200,30);
		add(l9);
		
		tf4=new JTextField(15);
		
		tf4.setBounds(305,410,300,30);
		add(tf4);

		
		
		
		
		l10=new JLabel("City:  ");
		l10.setFont(new Font("Arial",Font.BOLD,22));
		l10.setBounds(100,460,200,30);
		add(l10);
		
		tf5=new JTextField(15);
		
		tf5.setBounds(305,460,300,30);
		add(tf5);

		
		
		
		
		
		l11=new JLabel("Pin Code:  ");
		l11.setFont(new Font("Arial",Font.BOLD,22));
		l11.setBounds(100,510,200,30);
		add(l11);
		
		tf6=new JTextField(15);
		
		tf6.setBounds(305,510,300,30);
		add(tf6);

		
		
		
		l12=new JLabel("State:  ");
		l12.setFont(new Font("Arial",Font.BOLD,22));
		l12.setBounds(100,560,200,30);
		add(l12);
		
		tf7=new JTextField(15);
		
		tf7.setBounds(305,560,300,30);
		add(tf7);
		

		
		
		
		
		l13=new JLabel("Date:  ");
		l13.setFont(new Font("Arial",Font.BOLD,22));
		l13.setBounds(100,610,200,30);
		add(l13);

		
		
		
		
		
		l14=new JLabel("Month ");
		l14.setFont(new Font("Arial",Font.BOLD,22));
		l14.setBounds(100,660,200,30);
		add(l14);

		
		
		
		
		
		
		l15=new JLabel("Year ");
		l15.setFont(new Font("Arial",Font.BOLD,22));
		l15.setBounds(100,720,200,30);
		add(l15);

		
		
		
		
		
		
		
		
		
		
		

		
		


		
		
		

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		getContentPane().setBackground(Color.white);
		setVisible(true);
		setSize(800,700);
		setLocation(400,100);
		
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Signup obj=new Signup();
		

	}

}
