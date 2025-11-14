import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JRadioButton;
import javax.swing.JToggleButton;

public class calc {

	private JFrame frame;
	private JTextField textField;
	double intI;
	double intII;
	double total;
	String action;
	String answer;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					calc window = new calc();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public calc() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 676, 623);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		textField = new JTextField();
		textField.setFont(new Font("Calibri", Font.BOLD, 32));
		textField.setBounds(23, 10, 620, 106);
		frame.getContentPane().add(textField);
		textField.setColumns(10);
		
		JButton btnSin = new JButton("sin");
		btnSin.setEnabled(false);
		btnSin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double s=Math.sin(Double.parseDouble(textField.getText()));
				textField.setText(String.format("%f", s));
			}
		});
		btnSin.setFont(new Font("Calibri", Font.BOLD, 24));
		btnSin.setBounds(23, 140, 95, 72);
		frame.getContentPane().add(btnSin);
		
		JButton btn7 = new JButton("7");
		btn7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn7.getText();
				textField.setText(number);
			}
		});
		btn7.setFont(new Font("Calibri", Font.BOLD, 24));
		btn7.setBounds(23, 222, 95, 72);
		frame.getContentPane().add(btn7);
		
		JButton btnCos = new JButton("cos");
		btnCos.setEnabled(false);
		btnCos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double s=Math.cos(Double.parseDouble(textField.getText()));
				textField.setText(String.format("%f", s));
			}
		});
		btnCos.setFont(new Font("Calibri", Font.BOLD, 24));
		btnCos.setBounds(128, 140, 95, 72);
		frame.getContentPane().add(btnCos);
		
		JButton btn8 = new JButton("8");
		btn8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn8.getText();
				textField.setText(number);
			}
		});
		btn8.setFont(new Font("Calibri", Font.BOLD, 24));
		btn8.setBounds(128, 222, 95, 72);
		frame.getContentPane().add(btn8);
		
		JButton btnTan = new JButton("tan");
		btnTan.setEnabled(false);
		btnTan.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double s=Math.tan(Double.parseDouble(textField.getText()));
				textField.setText(String.format("%f", s));
			}
		});
		btnTan.setFont(new Font("Calibri", Font.BOLD, 24));
		btnTan.setBounds(233, 140, 95, 72);
		frame.getContentPane().add(btnTan);
		
		JButton btn9 = new JButton("9");
		btn9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn9.getText();
				textField.setText(number);
			}
		});
		btn9.setFont(new Font("Calibri", Font.BOLD, 24));
		btn9.setBounds(233, 222, 95, 72);
		frame.getContentPane().add(btn9);
		
		JButton btn4 = new JButton("4");
		btn4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn4.getText();
				textField.setText(number);
			}
		});
		btn4.setFont(new Font("Calibri", Font.BOLD, 24));
		btn4.setBounds(23, 304, 95, 72);
		frame.getContentPane().add(btn4);
		
		JButton btn5 = new JButton("5");
		btn5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn5.getText();
				textField.setText(number);
			}
		});
		btn5.setFont(new Font("Calibri", Font.BOLD, 24));
		btn5.setBounds(128, 304, 95, 72);
		frame.getContentPane().add(btn5);
		
		JButton btn6 = new JButton("6");
		btn6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn6.getText();
				textField.setText(number);
			}
		});
		btn6.setFont(new Font("Calibri", Font.BOLD, 24));
		btn6.setBounds(233, 304, 95, 72);
		frame.getContentPane().add(btn6);
		
		JButton btn3 = new JButton("3");
		btn3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn3.getText();
				textField.setText(number);
			}
		});
		btn3.setFont(new Font("Calibri", Font.BOLD, 24));
		btn3.setBounds(233, 386, 95, 72);
		frame.getContentPane().add(btn3);
		
		JButton btnB = new JButton("B");
		btnB.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String bck=null;
				if(textField.getText().length()>0) {
					StringBuilder str= new StringBuilder(textField.getText());
					str.deleteCharAt(textField.getText().length()-1);
					bck=str.toString();
					textField.setText(bck);
					
				}
			}
		});
		btnB.setFont(new Font("Calibri", Font.BOLD, 24));
		btnB.setBounds(338, 140, 95, 72);
		frame.getContentPane().add(btnB);
		
		JButton btnSqr = new JButton("x^2");
		btnSqr.setEnabled(false);
		btnSqr.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Double d=Double.parseDouble(textField.getText());
				total=d*d;
				textField.setText(String.format("%.2f",total));
			}
		});
		btnSqr.setFont(new Font("Calibri", Font.BOLD, 24));
		btnSqr.setBounds(338, 222, 95, 72);
		frame.getContentPane().add(btnSqr);
		
		JButton btnC = new JButton("AC");
		btnC.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textField.setText(null);
			}
		});
		btnC.setFont(new Font("Calibri", Font.BOLD, 24));
		btnC.setBounds(443, 140, 200, 72);
		frame.getContentPane().add(btnC);
		
		JButton btnBy = new JButton("1/x");
		btnBy.setEnabled(false);
		btnBy.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Double s=Double.parseDouble(textField.getText());
				total=1/s;
				textField.setText(String.format("%.2f",total));
			}
		});
		btnBy.setFont(new Font("Calibri", Font.BOLD, 24));
		btnBy.setBounds(338, 304, 95, 72);
		frame.getContentPane().add(btnBy);
		
		JButton btnSqrt = new JButton("x^-2");
		btnSqrt.setEnabled(false);
		btnSqrt.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double c=Math.sqrt(Double.parseDouble(textField.getText()));
				total=c;
				textField.setText(String.format("%.2f",total));
			}
		});
		btnSqrt.setFont(new Font("Calibri", Font.BOLD, 24));
		btnSqrt.setBounds(338, 386, 95, 72);
		frame.getContentPane().add(btnSqrt);
		
		JButton btn1 = new JButton("1");
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn1.getText();
				textField.setText(number);
			}
		});
		btn1.setFont(new Font("Calibri", Font.BOLD, 24));
		btn1.setBounds(23, 386, 95, 72);
		frame.getContentPane().add(btn1);
		
		JButton btn2 = new JButton("2");
		btn2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn2.getText();
				textField.setText(number);
			}
		});
		btn2.setFont(new Font("Calibri", Font.BOLD, 24));
		btn2.setBounds(128, 386, 95, 72);
		frame.getContentPane().add(btn2);
		
		JButton btnFac = new JButton("x!");
		btnFac.setEnabled(false);
		btnFac.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double r=Double.parseDouble(textField.getText());
				total=1;
				if(r==0) {
					textField.setText("1");
				}
				else {
					for(int i=1;i<=r;i++) {
						total*=i;
					}
					textField.setText(String.format("%.2f",total));
					}
				}
				
		});
		btnFac.setFont(new Font("Calibri", Font.BOLD, 24));
		btnFac.setBounds(443, 222, 95, 72);
		frame.getContentPane().add(btnFac);
		
		JButton btnAdd = new JButton("+");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				intI=Double.parseDouble(textField.getText());
				textField.setText("");
				action="+";
			}
		});
		btnAdd.setFont(new Font("Calibri", Font.BOLD, 24));
		btnAdd.setBounds(548, 222, 95, 72);
		frame.getContentPane().add(btnAdd);
		
		JButton btnLog = new JButton("Log");
		btnLog.setEnabled(false);
		btnLog.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Double l=Math.log(Double.parseDouble(textField.getText()));
				textField.setText(String.format("%f",l));
				
				
			}
		});
		btnLog.setFont(new Font("Calibri", Font.BOLD, 24));
		btnLog.setBounds(443, 304, 95, 72);
		frame.getContentPane().add(btnLog);
		
		JButton btnSub = new JButton("-");
		btnSub.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				intI=Double.parseDouble(textField.getText());
				textField.setText("");
				action="-";
			}
		});
		btnSub.setFont(new Font("Calibri", Font.BOLD, 24));
		btnSub.setBounds(548, 304, 95, 72);
		frame.getContentPane().add(btnSub);
		
		JButton btnPow = new JButton("x^y");
		btnPow.setEnabled(false);
		btnPow.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				intI=Double.parseDouble(textField.getText());
				textField.setText("");
				action="x^y";
			}
		});
		btnPow.setFont(new Font("Calibri", Font.BOLD, 24));
		btnPow.setBounds(443, 386, 95, 72);
		frame.getContentPane().add(btnPow);
		
		JButton btnMul = new JButton("*");
		btnMul.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				intI=Double.parseDouble(textField.getText());
				textField.setText("");
				action="*";
			}
		});
		btnMul.setFont(new Font("Calibri", Font.BOLD, 24));
		btnMul.setBounds(548, 386, 95, 72);
		frame.getContentPane().add(btnMul);
		
		JButton btn0 = new JButton("0");
		btn0.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn0.getText();
				textField.setText(number);
			}
		});
		btn0.setFont(new Font("Calibri", Font.BOLD, 24));
		btn0.setBounds(23, 468, 200, 72);
		frame.getContentPane().add(btn0);
		
		JButton btnDot = new JButton(".");
		btnDot.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btnDot.getText();
				textField.setText(number);
			}
		});
		btnDot.setFont(new Font("Calibri", Font.BOLD, 24));
		btnDot.setBounds(233, 468, 95, 72);
		frame.getContentPane().add(btnDot);
		
		JButton btnEql = new JButton("=");
		btnEql.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				intII=Double.parseDouble(textField.getText());
				if(action=="+") {
					total=intI+intII;
					answer=String.format("%.2f",total);
					textField.setText(answer);
				}
				else if(action=="-") {
					total=intI-intII;
					answer=String.format("%.2f",total);
					textField.setText(answer);
				}
				else if(action=="*") {
					total=intI*intII;
					answer=String.format("%.2f",total);
					textField.setText(answer);
				}
				else if(action=="/") {
					total=intI/intII;
					answer=String.format("%.2f",total);
					textField.setText(answer);
				}
				else if(action=="x^y") {
					total=Math.pow(intI, intII);
					answer=String.format("%f", total);
					textField.setText(answer);
				}
			}
		});
		btnEql.setFont(new Font("Calibri", Font.BOLD, 24));
		btnEql.setBounds(338, 468, 200, 72);
		frame.getContentPane().add(btnEql);
		
		JButton btnDiv = new JButton("/");
		btnDiv.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				intI=Double.parseDouble(textField.getText());
				textField.setText("");
				action="/";
			}
		});
		btnDiv.setFont(new Font("Calibri", Font.BOLD, 24));
		btnDiv.setBounds(548, 468, 95, 72);
		frame.getContentPane().add(btnDiv);
		
		JToggleButton btnMt = new JToggleButton("Moretools");
		btnMt.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnSin.setEnabled(false);
				btnCos.setEnabled(false);
				btnTan.setEnabled(false);
				btnFac.setEnabled(false);
				btnLog.setEnabled(false);
				btnPow.setEnabled(false);
				btnSqr.setEnabled(false);
				btnBy.setEnabled(false);
				btnSqrt.setEnabled(false);
				if(btnMt.isSelected()) {
					
					btnSin.setEnabled(true);
					btnCos.setEnabled(true);
					btnTan.setEnabled(true);
					btnFac.setEnabled(true);
					btnLog.setEnabled(true);
					btnPow.setEnabled(true);
					btnSqr.setEnabled(true);
					btnBy.setEnabled(true);
					btnSqrt.setEnabled(true);
					
				}
				
			}
		});
		btnMt.setFont(new Font("Calibri", Font.BOLD, 16));
		btnMt.setBounds(33, 555, 115, 21);
		frame.getContentPane().add(btnMt);
	}
}
