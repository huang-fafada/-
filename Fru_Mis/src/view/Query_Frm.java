package view;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import model.Fru;
import net.miginfocom.swing.MigLayout;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JButton;

import util.DbUtil;
import dao.FruDao;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;

public class Query_Frm extends JFrame {
	private JTextField textField;
	private JTextField textField_no;
	private JTextField textField_spec;
	private JTextField textField_pric;
	private JTextField textField_name;
	private JTextField textField_loca;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Query_Frm frame = new Query_Frm();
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
	public Query_Frm() {
		setResizable(false);
		setTitle("\u4FE1\u606F\u67E5\u8BE2");
		setBounds(100, 100, 755, 700);
		JLabel label = new JLabel("\u6C34 \u679C \u4FE1 \u606F \u67E5 \u8BE2");
		label.setFont(new Font("宋体", Font.BOLD, 28));
		
		JLabel label_1 = new JLabel("\u8BF7\u8F93\u5165\u7F16\u53F7");
		label_1.setFont(new Font("宋体", Font.BOLD, 27));
		
		textField = new JTextField();
		textField.setColumns(10);
		
		JLabel label_2 = new JLabel("\u7F16  \u53F7");
		label_2.setFont(new Font("宋体", Font.BOLD, 27));
		
		textField_no = new JTextField();
		textField_no.setColumns(10);
		
		JLabel label_3 = new JLabel("\u79CD  \u7C7B");
		label_3.setFont(new Font("宋体", Font.BOLD, 27));
		
		textField_spec = new JTextField();
		textField_spec.setColumns(10);
		
		JLabel label_4 = new JLabel("\u4EF7  \u683C");
		label_4.setFont(new Font("宋体", Font.BOLD, 27));
		
		textField_pric = new JTextField();
		textField_pric.setColumns(10);
		
		JLabel label_5 = new JLabel("\u540D  \u79F0");
		label_5.setFont(new Font("宋体", Font.BOLD, 27));
		
		textField_name = new JTextField();
		textField_name.setColumns(10);
		
		JLabel label_6 = new JLabel("\u4EA7  \u5730");
		label_6.setFont(new Font("宋体", Font.BOLD, 27));
		
		textField_loca = new JTextField();
		textField_loca.setColumns(10);
		
		JButton button_query = new JButton("\u67E5 \u8BE2");
		button_query.setFont(new Font("宋体", Font.BOLD, 26));
		button_query.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				noSearchActionPerformed(e);
			}
		});
		
		JButton button_rest = new JButton("\u91CD \u7F6E");
		button_rest.setFont(new Font("宋体", Font.BOLD, 26));
		button_rest.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				resetActionPerformed(e);
			}
		});
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.TRAILING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING, false)
						.addGroup(groupLayout.createSequentialGroup()
							.addGap(105)
							.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING)
								.addGroup(groupLayout.createSequentialGroup()
									.addComponent(label_1)
									.addPreferredGap(ComponentPlacement.RELATED))
								.addGroup(groupLayout.createSequentialGroup()
									.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING)
										.addComponent(label_4)
										.addComponent(label_5)
										.addComponent(label_2)
										.addComponent(label_3))
									.addPreferredGap(ComponentPlacement.UNRELATED))
								.addGroup(groupLayout.createSequentialGroup()
									.addComponent(label_6)
									.addGap(18)))
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addComponent(textField_loca, GroupLayout.DEFAULT_SIZE, 266, Short.MAX_VALUE)
								.addComponent(textField_name, GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
								.addComponent(textField_pric, GroupLayout.DEFAULT_SIZE, 254, Short.MAX_VALUE)
								.addComponent(textField_no, GroupLayout.DEFAULT_SIZE, 266, Short.MAX_VALUE)
								.addComponent(textField, GroupLayout.DEFAULT_SIZE, 266, Short.MAX_VALUE)
								.addComponent(textField_spec, GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)))
						.addGroup(groupLayout.createSequentialGroup()
							.addContainerGap()
							.addComponent(button_query, GroupLayout.PREFERRED_SIZE, 113, GroupLayout.PREFERRED_SIZE)
							.addGap(91)
							.addComponent(button_rest, GroupLayout.PREFERRED_SIZE, 110, GroupLayout.PREFERRED_SIZE)
							.addGap(39)))
					.addContainerGap(166, Short.MAX_VALUE))
				.addGroup(groupLayout.createSequentialGroup()
					.addContainerGap(214, Short.MAX_VALUE)
					.addComponent(label, GroupLayout.PREFERRED_SIZE, 275, GroupLayout.PREFERRED_SIZE)
					.addGap(197))
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(29)
					.addComponent(label, GroupLayout.PREFERRED_SIZE, 54, GroupLayout.PREFERRED_SIZE)
					.addGap(33)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(textField, GroupLayout.PREFERRED_SIZE, 50, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_1))
					.addGap(37)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(textField_no, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_2))
					.addGap(16)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(label_3)
						.addComponent(textField_spec, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE))
					.addGap(24)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(textField_pric, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_4))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(textField_name, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_5))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(textField_loca, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)
						.addComponent(label_6))
					.addGap(36)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(button_rest, GroupLayout.PREFERRED_SIZE, 43, GroupLayout.PREFERRED_SIZE)
						.addComponent(button_query, GroupLayout.PREFERRED_SIZE, 48, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(48, Short.MAX_VALUE))
		);
		getContentPane().setLayout(groupLayout);
	}
	private void noSearchActionPerformed(ActionEvent evt) {
		// TODO Auto-generated method stub
		String s_stuname=this.textField.getText();
		Fru fruit=new Fru();
		fruit.setNo(s_stuname);
		Connection con=null;
		try {
			con=DbUtil.getCon();
			ResultSet rs=FruDao.list(con, fruit);
			
			while(rs.next()){
				textField_no.setText(rs.getString("编号"));
				textField_spec.setText(rs.getString("种类"));
				textField_pric.setText(rs.getString("价格"));
				textField_name.setText(rs.getString("名称"));
				textField_loca.setText(rs.getString("产地"));
			
				int m=rs.getRow();
				if(m>=0)
					System.out.println(m);	}
		}catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally{
			try {
				DbUtil.closeCon(con);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
	private void resetActionPerformed(ActionEvent evt) {
		this.resetValues();
	}
	private void resetValues(){
		this.textField_no.setText("");
		this.textField_spec.setText("");
		this.textField_pric.setText("");
		this.textField_name.setText("");
		this.textField_loca.setText("");
	
	}

}
