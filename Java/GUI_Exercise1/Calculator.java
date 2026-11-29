import java.awt.*;
import java.awt.event.*;

public class Calculator {
	static final String DSG = "DSG Calculator";  
	static Font numFont = new Font("Serif", Font.BOLD, 16);
	static Font opFont  = new Font("SansSerif", Font.BOLD, 22);
	
	static Frame frm = new Frame(DSG);
	
	static Panel pnl_1_to_9 = new Panel(new GridLayout(3, 3));
	static Panel operator = new Panel(new GridLayout(4, 1));
	static Panel equAndCls =  new Panel(new GridLayout(2, 1, 0, 6));
	
	static Button zero = new Button("0");
	static Button point = new Button(".");
	
	static Label monitor = new Label("0", Label.RIGHT);
	static Label displayName = new Label(DSG, Label.LEFT);
	
	
	public static void main(String[] args) {
		frm.setLayout(null);
		frm.setSize(440, 300);
		frm.setResizable(false);
		
		monitor.setBounds(30, 45, 265, 52);
		monitor.setBackground(Color.pink);
		monitor.setFont(new Font("Serif", Font.BOLD, 28));
		
		displayName.setBounds(310, 60, 120, 20);
		displayName.setFont(new Font("SansSerif", Font.ITALIC | Font.BOLD, 13));
		
		pnl_1_to_9.setBounds(30, 108, 185, 120);
		for(int i = 1; i <= 9; i++) {
			Button btn = new Button(Integer.toString(i));
			btn.setFont(numFont);
			pnl_1_to_9.add(btn);
		}
		
		zero.setBounds(30, 228, 123, 40);
		zero.setFont(numFont);
		point.setBounds(153, 228, 62, 40);
		point.setFont(numFont);
		
		operator.setBounds(235, 108, 60, 160);
		String[] operators = {"+", "-", "x", "/"};
		for(String op: operators) {
			Button btn = new Button(op);
			btn.setForeground(Color.blue);
			btn.setFont(opFont);
			operator.add(btn);
		}
		
		equAndCls.setBounds(315, 108, 88, 160);
		String[] control = {"=", "Clear"};
		for(String co: control) {
			Button btn = new Button(co);
			btn.setForeground(Color.red);
			btn.setFont(opFont);
			equAndCls.add(btn);
		}
		
		frm.add(monitor);
		frm.add(displayName);
		frm.add(pnl_1_to_9);
		frm.add(operator);
		frm.add(equAndCls);
		frm.add(point);
		frm.add(zero);
		
		frm.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});
		
		frm.setVisible(true);
	}

}

