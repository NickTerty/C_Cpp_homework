package dsb;
import java.awt.*;
import java.awt.event.*;
import java.math.*;

public class Calculator {
	static final String DSG = "DSG Calculator";  
	static Font numFont = new Font("Serif", Font.BOLD, 16);
	static Font opFont  = new Font("SansSerif", Font.BOLD, 22);
	
	static Frame frm = new Frame(DSG);
	
	static Panel pnl_1_to_9 = new Panel(new GridLayout(3, 3));
	static Panel operator = new Panel(new GridLayout(4, 1));
	static Panel control =  new Panel(new GridLayout(2, 1, 0, 6));
	
	static Button zero = new Button("0");
	static Button point = new Button(".");
	
	static Label monitor = new Label("0", Label.RIGHT);
	static Label displayName = new Label(DSG, Label.LEFT);
	
	static boolean isWait = false;
	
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
			btn.addActionListener(new DigitListener());
			
			pnl_1_to_9.add(btn);
		}
		
		zero.setBounds(30, 228, 123, 40);
		zero.setFont(numFont);
		zero.addActionListener(new DigitListener());
		
		point.setBounds(153, 228, 62, 40);
		point.setFont(numFont);
		point.addActionListener(new DigitListener());
		
		operator.setBounds(235, 108, 60, 160);
		String[] operators = {"+", "-", "x", "/"};
		for(String op: operators) {
			Button btn = new Button(op);
			btn.setForeground(Color.blue);
			btn.setFont(opFont);
			btn.addActionListener(new OperatorListener());
			
			operator.add(btn);
		}
		
		control.setBounds(315, 108, 88, 160);
		String[] controlSignal = {"=", "Clear"};
		for(String co: controlSignal) {
			Button btn = new Button(co);
			btn.setForeground(Color.red);
			btn.setFont(opFont);
			btn.addActionListener(new ControlListener());
			control.add(btn);
		}
		
		frm.add(monitor);
		frm.add(displayName);
		frm.add(pnl_1_to_9);
		frm.add(operator);
		frm.add(control);
		frm.add(point);
		frm.add(zero);
		
		frm.addWindowListener(new WinLis());
		
		
		frm.setVisible(true);
	}
	
	// exit if press 'X'
	static class WinLis extends WindowAdapter{
		public void windowClosing(WindowEvent e) {
			System.exit(0);
		}
	}
	
	static class DigitListener implements ActionListener{
		public void actionPerformed(ActionEvent e) {
			Button button = (Button)e.getSource();
			
			String buttonLabel = button.getLabel();
			String monitorLabel = monitor.getText();
			if(!isWait) {
				if(buttonLabel.equals(".")) {
					if(!monitorLabel.contains(".")) {
						monitor.setText(monitorLabel + ".");
					}
				}
				else {
					if(monitorLabel.equals("0")) {
						monitor.setText(buttonLabel);
					}
					else {
						monitor.setText(monitorLabel + buttonLabel);
					}
				}
			}
			else {
				if(buttonLabel.equals(".")) {
					monitor.setText("0.");
				}
				else {
					monitor.setText(buttonLabel);
				}
				isWait = false;
			}
		}
	}
	
	static double firstNum = 0;
	static double secondNum = 0;
	static String operatorWait = ""; 
	
	static class OperatorListener implements ActionListener{
		public void actionPerformed(ActionEvent e) {
			Button button = (Button)e.getSource();
			String buttonLabel = button.getLabel();
			String monitorLabel = monitor.getText();
			if(!monitorLabel.equals("Error")) {
				if(!operatorWait.isEmpty() && isWait) {
					operatorWait = buttonLabel;
				}
				else if(!operatorWait.isEmpty() && !isWait) {
					calculate();
					monitorLabel = monitor.getText();
					if(monitorLabel.equals("Error")) {
						return;
					}
				}
				firstNum = Double.parseDouble(monitorLabel);
				operatorWait = buttonLabel;
				
				isWait = true;
			}			
		}
	}
	
	static class ControlListener implements ActionListener{
		public void actionPerformed(ActionEvent e) {
			Button button = (Button)e.getSource();
			String buttonLabel = button.getLabel();
			String monitorLabel = monitor.getText();
			
			if(buttonLabel.equals("Clear")) {
				monitor.setText("0");

				isWait = false;
				firstNum = 0;
				operatorWait = "";
			}
			else {
				calculate();
			}
		}
	}
	
	static void calculate() {
		String monitorLabel = monitor.getText();
		
		if(!operatorWait.isEmpty()) {
			secondNum = Double.parseDouble(monitorLabel);
			String output = "";
			double result = 0;
			long check = 0;
			
			if(operatorWait.equals("+")) {
				result = firstNum + secondNum;
			}
			else if(operatorWait.equals("-")) {
				result = firstNum - secondNum;
			}
			else if(operatorWait.equals("x")) {
				result = firstNum * secondNum;
			}
			else {
				if(secondNum == 0) {
					monitor.setText("Error");
					isWait = true;
					operatorWait = "";
					return;
				}
				else {
					result = firstNum / secondNum;
				}
			}
			
			check = (long)result;
			if(check == result) {
				output = Long.toString(check);
			}
			else {
				// Fix float error
				result = result * Math.pow(10, 10);
				result = Math.round(result);
				result = result / Math.pow(10, 10);
				
				output = Double.toString(result);
			}
			
			monitor.setText(output);
			isWait = true;
			operatorWait = "";
		}
	}
}
