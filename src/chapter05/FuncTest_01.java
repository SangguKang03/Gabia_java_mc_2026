package chapter05;

import javax.swing.JOptionPane;

public class FuncTest_01 {

	//메서드
	//int num1, int num2 => 매개변
	
	public static void main(String[] args) {
		int sum = num1 + num1;
		System.out.println("두 수의 합: " + sum);
		
	}
	// ---------------------------------------
	
	public staitic void main(String[] args) {
		int a,b;
		
		a=Integer.parseInt(JOptionPane.showInputDialog("값1: "));
		b=Integer.parseInt(JOptionPane.showInputDialog("값2: "));
		
		/*
		 * int sum a+b;
		 * System.out.println("두수의합: +sum);
		 */
		sum(a,b);
		
	}
}
