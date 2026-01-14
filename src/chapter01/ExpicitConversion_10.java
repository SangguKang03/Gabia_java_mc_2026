package chapter01;

public class ExpicitConversion_10 {

	public static void main(String[] args) {
		// 명시적 형변환(캐스팅)
	int iNum = 100;
	byte bNum = (byte) iNum; //-128 ~ 127
	System.out.println(bNum);
	
	// 잘못된 캐스팅
	int iNum2=1000;
	byte bNum2=(byte)iNum; // -128 ~ 127
	System.out.println(bNum2); // 유실된 결과값(손실값)
	
	System.out.println("------------------------------");
	
	double dNum1 = 1.2f; //8byte
	float fNum1=0.9f; //4byte

	int iNum3=(int) (dNum1+fNum1); // 1.2+0.9=2.1 int로 변환해서출력했기때문에 정수형으로 짤라버린다.
	
	int iNum4=(int) dNum1+(int)fNum1; // 1+0=1정수로 짤라버린
	
	System.out.println(iNum3);
	System.out.println(iNum4);
	}

}
