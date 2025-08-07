package view;

import view.Main_Frm;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JLabel;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.LayoutStyle.ComponentPlacement;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main_Frm extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Main_Frm frame = new Main_Frm();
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
	public Main_Frm() {
		setTitle("\u6C34\u679C\u4FE1\u606F\u7BA1\u7406\u7CFB\u7EDF\u4E3B\u754C\u9762");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1043, 736);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		JLabel label = new JLabel("\u6B22\u8FCE\u4F7F\u7528\u6C34\u679C\u4FE1\u606F\u7BA1\u7406\u7CFB\u7EDF");
		label.setFont(new Font("宋体", Font.BOLD, 35));
		
		JButton Add_Button = new JButton("\u6DFB\u52A0\u6C34\u679C\u4FE1\u606F");
		Add_Button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				loginActionPerformed(e);
			}
		});
		Add_Button.setForeground(Color.BLACK);
		Add_Button.setFont(new Font("宋体", Font.BOLD, 30));
		Add_Button.setBackground(Color.LIGHT_GRAY);
		
		JButton button_del = new JButton("\u5220\u9664\u6C34\u679C\u4FE1\u606F");
		button_del.setFont(new Font("宋体", Font.BOLD, 30));
		button_del.setBackground(Color.LIGHT_GRAY);
		
		JButton Button_inqu = new JButton("\u67E5\u8BE2\u6C34\u679C\u4FE1\u606F");
		Button_inqu.setBackground(Color.LIGHT_GRAY);
		Button_inqu.setFont(new Font("宋体", Font.BOLD, 30));
		Button_inqu.setForeground(Color.BLACK);
		
		JButton button_view = new JButton("\u6D4F\u89C8\u6C34\u679C\u4FE1\u606F");
		button_view.setBackground(Color.LIGHT_GRAY);
		button_view.setFont(new Font("宋体", Font.BOLD, 30));
		
		JButton button_chan = new JButton("\u4FEE\u6539\u6C34\u679C\u4FE1\u606F");
		button_chan.setBackground(Color.LIGHT_GRAY);
		button_chan.setFont(new Font("宋体", Font.BOLD, 30));
		
		JButton button_quit = new JButton("\u9000\u51FA\u6C34\u679C\u4FE1\u606F");
		button_quit.setBackground(Color.LIGHT_GRAY);
		button_quit.setFont(new Font("宋体", Font.BOLD, 30));
		GroupLayout gl_contentPane = new GroupLayout(contentPane);
		gl_contentPane.setHorizontalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGap(237)
					.addComponent(label)
					.addContainerGap(326, Short.MAX_VALUE))
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGap(84)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
						.addComponent(Button_inqu, GroupLayout.DEFAULT_SIZE, 340, Short.MAX_VALUE)
						.addComponent(Add_Button, Alignment.LEADING, GroupLayout.PREFERRED_SIZE, 340, Short.MAX_VALUE)
						.addComponent(button_del, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 340, Short.MAX_VALUE))
					.addGap(146)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
						.addComponent(button_quit, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
						.addComponent(button_chan, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
						.addComponent(button_view, GroupLayout.DEFAULT_SIZE, 319, Short.MAX_VALUE))
					.addGap(118))
		);
		gl_contentPane.setVerticalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGap(73)
					.addComponent(label)
					.addGap(83)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
						.addComponent(Add_Button, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 55, Short.MAX_VALUE)
						.addComponent(button_view, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
					.addGap(76)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addComponent(button_chan, GroupLayout.DEFAULT_SIZE, 56, Short.MAX_VALUE)
						.addComponent(button_del, GroupLayout.DEFAULT_SIZE, 53, Short.MAX_VALUE))
					.addGap(68)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
						.addComponent(Button_inqu, GroupLayout.DEFAULT_SIZE, 62, Short.MAX_VALUE)
						.addComponent(button_quit, GroupLayout.DEFAULT_SIZE, 62, Short.MAX_VALUE))
					.addGap(140))
		);
		contentPane.setLayout(gl_contentPane);
	}
	private void loginActionPerformed(ActionEvent evt) {
	new Add_Info().setVisible(true);
	}
}
