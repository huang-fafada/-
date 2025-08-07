package view;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;

import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JButton;
import javax.swing.JTextField;

import model.Fru;
import util.DbUtil;
import util.StringUtil;
import dao.FruDao;
import dao.UserDao;

public class Add_Info extends JFrame {

	private JPanel contentPane;
	private JTextField textField_no;
	private JTextField textField_spec;
	private JTextField textField_name;
	private JTextField textField_pric;
	private JTextField textField_loca;
	private DbUtil dbUtil=new DbUtil();
	private UserDao userDao=new UserDao();
	private FruDao frudao=new FruDao(); 

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Add_Info frame = new Add_Info();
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
	public Add_Info() {
		setTitle("\u6C34\u679C\u4FE1\u606F\u6DFB\u52A0");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 931, 762);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		JLabel lblNewLabel = new JLabel("\u6C34 \u679C \u4FE1 \u606F \u6DFB \u52A0");
		lblNewLabel.setFont(new Font("宋体", Font.BOLD, 35));
		
		JLabel fru__no = new JLabel("\u7F16   \u53F7");
		fru__no.setFont(new Font("宋体", Font.BOLD, 30));
		
		JLabel fru_spec = new JLabel("\u79CD   \u7C7B");
		fru_spec.setFont(new Font("宋体", Font.BOLD, 30));
		
		JLabel fru_name = new JLabel("\u540D   \u79F0");
		fru_name.setFont(new Font("宋体", Font.BOLD, 30));
		
		JLabel fru_pric = new JLabel("\u4EF7   \u683C");
		fru_pric.setFont(new Font("宋体", Font.BOLD, 30));
		
		JLabel fru_loca = new JLabel("\u4EA7   \u5730");
		fru_loca.setFont(new Font("宋体", Font.BOLD, 30));
		
		textField_no = new JTextField();
		textField_no.setColumns(10);
		
		textField_spec = new JTextField();
		textField_spec.setColumns(10);
		
		textField_name = new JTextField();
		textField_name.setColumns(10);
		
		textField_pric = new JTextField();
		textField_pric.setColumns(10);
		
		textField_loca = new JTextField();
		textField_loca.setColumns(10);
		
		JButton log_in = new JButton("\u767B   \u5F55");
		log_in.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				infoAddActionPerfromed(e);
			}
		});



		log_in.setFont(new Font("宋体", Font.BOLD, 29));
		
		JButton resert = new JButton("\u91CD   \u7F6E");
		resert.setFont(new Font("宋体", Font.BOLD, 29));
		GroupLayout gl_contentPane = new GroupLayout(contentPane);
		gl_contentPane.setHorizontalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(157)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
								.addComponent(fru_loca, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(fru_name, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(fru_pric, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(fru_spec, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(fru__no, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
							.addGap(57)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
								.addGroup(gl_contentPane.createSequentialGroup()
									.addGap(2)
									.addComponent(textField_no, GroupLayout.PREFERRED_SIZE, 327, GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_contentPane.createSequentialGroup()
									.addPreferredGap(ComponentPlacement.RELATED)
									.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
										.addComponent(textField_spec, GroupLayout.PREFERRED_SIZE, 327, GroupLayout.PREFERRED_SIZE)
										.addComponent(textField_pric, GroupLayout.PREFERRED_SIZE, 327, GroupLayout.PREFERRED_SIZE)
										.addComponent(textField_name, GroupLayout.PREFERRED_SIZE, 327, GroupLayout.PREFERRED_SIZE)
										.addComponent(textField_loca, GroupLayout.PREFERRED_SIZE, 327, GroupLayout.PREFERRED_SIZE)))))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(215)
							.addComponent(log_in)
							.addGap(211)
							.addComponent(resert))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(317)
							.addComponent(lblNewLabel)))
					.addContainerGap(214, Short.MAX_VALUE))
		);
		gl_contentPane.setVerticalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(169)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
								.addComponent(fru__no, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(textField_no, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(67)
							.addComponent(lblNewLabel)
							.addPreferredGap(ComponentPlacement.RELATED, 123, Short.MAX_VALUE)))
					.addGap(28)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
						.addComponent(textField_spec, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)
						.addComponent(fru_spec))
					.addGap(34)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(fru_pric)
						.addComponent(textField_pric, GroupLayout.PREFERRED_SIZE, 47, GroupLayout.PREFERRED_SIZE))
					.addGap(30)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(fru_name)
						.addComponent(textField_name, GroupLayout.PREFERRED_SIZE, 45, GroupLayout.PREFERRED_SIZE))
					.addGap(34)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
						.addComponent(fru_loca)
						.addComponent(textField_loca, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE))
					.addGap(89)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(log_in)
						.addComponent(resert))
					.addContainerGap(34, Short.MAX_VALUE))
		);
		contentPane.setLayout(gl_contentPane);
	}
	private void infoAddActionPerfromed(ActionEvent evt) {
		// TODO Auto-generated method stub
		String fru_no=this.textField_no.getText();//得到用户输入的学院信息
		String fru_name=this.textField_name.getText();//班级名称
		String fru_spec=this.textField_spec.getText();//班级备注
		String fru_pric=this.textField_pric.getText();
		String fru_loca=this.textField_loca.getText();
		
		                  
		//进行判断是否为空
		if(StringUtil.isEmpty(fru_no)){
			JOptionPane.showMessageDialog(null, "编号不能为空");
			return;
		}
		if(StringUtil.isEmpty(fru_name)){
			JOptionPane.showMessageDialog(null, "名称不能为空");
			return;
		}
		if(StringUtil.isEmpty(fru_spec)){
			JOptionPane.showMessageDialog(null, "种类不能为空");
			return;//如果出现错误终止执行下面
		}
		if(StringUtil.isEmpty(fru_pric)){
			JOptionPane.showMessageDialog(null, "价格不能为空");
			return;//如果出现错误终止执行下面
		}
		
		if(StringUtil.isEmpty(fru_loca)){
			JOptionPane.showMessageDialog(null, "产地不能为空");
			return;//如果出现错误终止执行下面
		}
			
		Fru fruit=new Fru(fru_no, fru_spec, fru_pric, fru_name,fru_loca);
		Connection con=null;
		try {con=DbUtil.getCon();
					int n=frudao.add(con, fruit);
				    System.out.println(n);
			        if(n==1){
				      JOptionPane.showMessageDialog(null, "水果信息添加成功！");
				       resetValues();
			          }
			        else{
				      JOptionPane.showMessageDialog(null, "水果信息添加成功！");
			          }
		          
				
			  }catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally{
			try {
				DbUtil.closeCon(con);//关闭数据库
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}}
	private void resetValues(){
		this.textField_no.setText("");
		this.textField_name.setText("");
		this.textField_spec.setText("");
		this.textField_pric.setText("");
		this.textField_loca.setText("");
		
	}
}
