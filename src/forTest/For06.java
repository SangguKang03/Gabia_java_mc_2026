package forTest;

public class For06 {

	public static void main(String[] args) {
		// 1부터 100까지의 수 중에서 3의 배수를 찾아 합을 계산하세요
		//#1
		int sum =0;
		for( int i=0;i<=100/3;i++) {
			sum+=3*i;
		}
		System.out.println("1부터 100까지의 수 중에서 3의 배수의 합은: " + sum);
		
		//#2
		int sum1 = 0;
		for( int a=1; a<=100;a++) {
			if(a % 2==0) {
				sum1 += a;
			}
		}
		System.out.println("3의 배수의 합은: " + sum1);
	}

}
