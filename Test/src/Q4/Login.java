package Q4;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.http.WebSocket.Listener;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class Login extends JFrame implements Listener{
	public Login() {
		
		JLabel jLabel = new JLabel("Login Here");
		JLabel jLabel2 = new JLabel("Username");
		JLabel jLabel3 = new JLabel("Password");
		
		JTextField field = new JTextField(20);
		JTextField field2 = new JTextField(20);
		
		JButton button = new JButton("Submit");
		JButton button2 = new JButton("Reset");
		
		
		add(jLabel);
		add(jLabel2);
		add(field);
		add(jLabel3);
		add(field2);
		add(button);
		add(button2);
		
		button.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					ResultSet resultSet = GetConnection.getConnection().prepareStatement("select * from user where name = 'admin02'").executeQuery();
					while(resultSet.next()) {
						String uname = resultSet.getString("name");
						String pass = resultSet.getString("pass");
						
						if(field.getText().equals(uname) && field2.getText().equals(pass)) {
							System.out.println("User Login");
							field.setText("");
							field2.setText("");
						}
					}
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				
				// TODO Auto-generated method stub
				
			}
		});
		
		button2.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				field.setText("");
				field2.setText("");
			}
		});
		setLayout(new FlowLayout());
		setSize(400,400);
		setVisible(true);
	}
		
	public static void main(String[] args) {
		new Login();
	}

}
