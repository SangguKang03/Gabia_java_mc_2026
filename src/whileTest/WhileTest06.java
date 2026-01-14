package whileTest;

import java.util.Scanner;

public class WhileTest06 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		int num, cnt=0, sum=0;
		double avg;
		
		while(true) {
			System.out.println("숫자를 입력하세요(stio->0): ");
			num = scan.nextInt();
			if(num==0) {
				break;
			}
			cnt++;
			sum+=num;
		}
		avg = (double)sum/cnt;
		//입력된 숫가의 갯수, 총합, 평균
		System.out.println("입력된 숫자의 갯수: " + cnt + "\n");
		System.out.println("입력된 숫자 합: " + sum + "\n");
		System.out.println("입력된 숫자의 갯수: " + cnt + "\n");
	}
	

}
