package forTest;

public class For09 {

	public static void main(String[] args) {
		
		for(int item = 1; item<=3; item++) {//3가지상품 
			
			//상품 종류 결정 
			String name = "";
			int price = 0;
			
			if(item == 1) {
				name = "연필";
				price = 500;
			}else if(item == 2) {
				name = "공책";
				price = 1000;
			}else if(item == 3) {
				name = "지우개";
				price = 300;
			}
			System.out.println("===" + name + "===");
			
			// 개수별 가격 출력
			for(int count = 1; count <=5;count ++) {
				System.out.println(name + " " + count + "개: " + (price * count) + "원");
			}
		System.out.println();
		}

	}

}
