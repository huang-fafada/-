package view;

import dao.UserDao;
import model.User;
import util.DbUtil;
import util.StringUtil;
import view.Main_Frm;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JLabel;

import java.awt.Color;

import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.sql.Connection;

public class Logon extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8581067850596579224L;
	private JPanel contentPane;
	private JTextField userName;
	private JPasswordField password;
	private DbUtil dbUtil=new DbUtil();
	private UserDao userDao=new UserDao();


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Logon frame = new Logon();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Logon() {
		setTitle("\u7528\u6237\u767B\u9646");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1037, 640);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		JLabel label = new JLabel("\u6B22\u8FCE\u4F7F\u7528\u6C34\u679C\u4FE1\u606F\u7BA1\u7406\u7CFB\u7EDF");
		label.setFont(new Font("华文中宋", Font.BOLD, 35));
		label.setBackground(Color.LIGHT_GRAY);
		
		JLabel label_1 = new JLabel("\u8D26  \u53F7");
		label_1.setFont(new Font("华文中宋", Font.BOLD, 30));
		
		JLabel label_2 = new JLabel("\u5BC6  \u7801");
		label_2.setFont(new Font("华文中宋", Font.BOLD, 30));
		
		userName = new JTextField();
		userName.setBackground(Color.WHITE);
		userName.setForeground(Color.LIGHT_GRAY);
		userName.setColumns(10);
		
		password = new JPasswordField();
		password.setBackground(Color.WHITE);
		
		JButton loginBut = new JButton("\u767B \u5F55");
		loginBut.setForeground(Color.BLACK);
		loginBut.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				loginActionPerformed(e);
			}
		});
		loginBut.setBackground(Color.GRAY);
		loginBut.setFont(new Font("华文中宋", Font.BOLD, 27));
		
		JButton resetBut = new JButton("\u91CD \u7F6E");
		resetBut.setBackground(Color.GRAY);
		resetBut.setFont(new Font("华文中宋", Font.BOLD, 27));
		resetBut.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
			}
		});
		GroupLayout gl_contentPane = new GroupLayout(contentPane);
		gl_contentPane.setHorizontalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGap(260)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(label, GroupLayout.PREFERRED_SIZE, 455, GroupLayout.PREFERRED_SIZE)
							.addContainerGap())
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
								.addGroup(gl_contentPane.createSequentialGroup()
									.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
										.addComponent(label_2)
										.addComponent(label_1))
									.addGap(63)
									.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
										.addComponent(password, GroupLayout.DEFAULT_SIZE, 191, Short.MAX_VALUE)
										.addComponent(userName, GroupLayout.PREFERRED_SIZE, 279, GroupLayout.PREFERRED_SIZE)))
								.addGroup(gl_contentPane.createSequentialGroup()
									.addComponent(loginBut, GroupLayout.PREFERRED_SIZE, 115, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.RELATED, 160, Short.MAX_VALUE)
									.addComponent(resetBut, GroupLayout.PREFERRED_SIZE, 107, GroupLayout.PREFERRED_SIZE)
									.addGap(40)))
							.addGap(319))))
		);
		gl_contentPane.setVerticalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addContainerGap()
					.addComponent(label, GroupLayout.PREFERRED_SIZE, 87, GroupLayout.PREFERRED_SIZE)
					.addGap(59)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(label_1)
						.addComponent(userName, GroupLayout.PREFERRED_SIZE, 59, GroupLayout.PREFERRED_SIZE))
					.addGap(66)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(label_2)
						.addComponent(password, GroupLayout.PREFERRED_SIZE, 58, GroupLayout.PREFERRED_SIZE))
					.addGap(58)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
						.addComponent(resetBut, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
						.addComponent(loginBut, GroupLayout.DEFAULT_SIZE, 56, Short.MAX_VALUE))
					.addContainerGap(99, Short.MAX_VALUE))
		);
		contentPane.setLayout(gl_contentPane);
		//设置窗口居中显示
				this.setLocationRelativeTo(null);
			}
			/**
			 * 用户登录操作
			 * @param evt
			 */
			@SuppressWarnings("unused")
			private void loginActionPerformed(ActionEvent evt) {
				// TODO Auto-generated method stub
				String userName=this.userName.getText();
				String passWord=new String(this.password.getPassword());
				if(StringUtil.isEmpty(userName)){
					JOptionPane.showMessageDialog(null, "用户名不能为空");
					return;
				}
				if(StringUtil.isEmpty(passWord)){
					JOptionPane.showMessageDialog(null, "密码不能为空");
					return;
				}
				User user=new User(userName,passWord);
				Connection con=null;
				try {
					con=dbUtil.getCon();
					User currenUser=userDao.login(con, user);
					if(currenUser!=null){
						dispose();//销毁当前窗口
						new Main_Frm().setVisible(true);
					}else{
						JOptionPane.showMessageDialog(null, "用户名或者密码错误");
					}
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}finally{
					try {
						dbUtil.closeCon(con);//关闭数据库
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
			@SuppressWarnings("unused")
			private void resetActionPerformed(ActionEvent evt) {
				// TODO Auto-generated method stub
				this.userName.setText("");
				this.password.setText("");
}
}
