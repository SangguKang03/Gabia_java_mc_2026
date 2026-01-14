package whileTest;

import java.util.Scanner;

public class Example03 {

	public static void main(String[] args) {
		
		boolean run=true; //sw
		int balance=0; //예금(+), 출금(-)
		
		Scanner scan=new Scanner(System.in);
		
		
		while(run) {
			System.out.println("-------------------------------------");
			System.out.println("1.예금 | 2.출금 | 3.잔고 | 4.종료");
			System.out.println("-------------------------------------");
			System.out.print("선택> ");
			
			int menuNum=Integer.parseInt(scan.nextLine());
			//nextInt()로 받으면 정수만 menuNum에 입력되고 엔터를 입력하는 순간 한줄이 버퍼에 담김
			//이후에 scan.nextLine()를 사용하면 버퍼의 한줄을 가져와서 에러 발생
		
			switch(menuNum) {
			case 1: 
				System.out.println("예금액: ");
				int money = Integer.parseInt(scan.nextLine());
				balance+= money;
				break;
			case 2: 
				System.out.println("출금액: ");
				int money2 = Integer.parseInt(scan.nextLine());
				balance -= money2;
				break;
			case 3: 
				System.out.println("잔고액: ");
				System.out.println(balance);
				break;
			case 4: 
				run=false;
				break;
			}//switch
			System.out.println();
	}//while
		System.out.println("프로그램 종료!");
}
}