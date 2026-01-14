package forTest;

public class For10 {

	public static void main(String[] args) {
		// 3명의 캐릭터
		for( int character =1; character <=3; character++) {
			
			String name ="";
			int baseGold = 0;
			
			//캐릭터 종류 결정
			if(character == 1) {
				name="전사";
			baseGold = 1000;
			}else if(character == 2) {
				name = "마법사";
			baseGold = 1500;
			}else {
				name = "궁수";
				baseGold = 1200;
			}
			System.out.println("===" + name + "===");
			
			int totalGold = 0; // 누적 골드 
			
			// 레벨 1 -> 5까지 레벨업
			for(int level = 1; level < 5; level++) {
				int reward = baseGold * level; // 레벨업 
			}
		}

	}

}
