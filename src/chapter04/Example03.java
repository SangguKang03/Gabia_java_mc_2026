package chapter04;

import java.util.Scanner;

public class Example03 {

	public static void main(String[] args) {

		/*
		 * 📌 프로그램 설명
		 * 1. 1~10 사이의 숫자를 사용자에게 입력받는다.
		 * 2. numbers 배열 안에 그 숫자가 있는지 하나씩 확인한다.
		 * 3. 있다면 몇 번째 위치에 있는지 출력한다.
		 * 4. 없다면 "찾을 수 없음" 메시지를 출력한다.
		 */

		// 0번 인덱스부터 시작하는 정수 배열
		int[] numbers = { 10, 3, 2, 1, 4, 8, 7, 9, 5, 6 };

		int target;      // 사용자가 찾고 싶은 숫자
		int index = -1;  // 찾은 위치 저장용 변수 (-1은 아직 못 찾았다는 의미)

		// 키보드 입력을 받기 위한 Scanner 객체 생성
		Scanner scan = new Scanner(System.in);

		// 사용자에게 숫자 입력 안내
		System.out.println("찾고 싶은 숫자를 1에서 10 사이로 입력하세요 : ");

		// 사용자로부터 숫자 입력 받기
		target = scan.nextInt();

		/*
		 * 배열을 처음부터 끝까지 하나씩 확인하는 반복문
		 * i = 0 → 배열의 첫 번째 값
		 * i < numbers.length → 배열 끝까지 반복
		 */
		for (int i = 0; i < numbers.length; i++) {

			// 배열의 i번째 값이 사용자가 입력한 값과 같다면
			if (numbers[i] == target) {

				// 위치 저장 (사람 기준으로 보기 위해 +1)
				index = i + 1;

				// 이미 찾았으므로 반복문 종료
				break;
			}
		}

		/*
		 * index가 -1이면 아직도 못 찾았다는 뜻
		 * -1이 아니라면 찾았다는 뜻
		 */
		if (index != -1) {
			System.out.println(index + "번째 위치에서 " + target + "을(를) 찾았습니다.");
		} else {
			System.out.println("배열에 존재하지 않는 숫자입니다.");
		}

		// Scanner 사용 후 닫아주는 것이 좋다
		scan.close();
	}
}
