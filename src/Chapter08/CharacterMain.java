package Chapter08;

import java.util.Scanner;

public class CharacterMain {
		        /*
		         * Main 클래스에서 다음 조건을 만족하도록 구현하시오.
		         * 사용자로부터 기본 공격력을 입력받는다.
		         * Character 타입 배열에 Warrior, Mage 객체를 저장한다.
		         * for-each문을 이용하여 캐릭터별 공격력을 출력한다.
		         * 클래스 이름은 getClass().getSimpleName()으로 출력한다.
		         */
		        
		        // 기본 공격력 입력받기
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		  // 기본 공격력 입력받기
        System.out.print("기본 공격력을 입력하세요: ");
        int basepower = scan.nextInt();
        
        // Character 타입 배열에 Warrior, Mage 객체 저장
        Character[] characters = new Character[2];
        characters[0] = new Warrior();
        characters[1] = new Mage();
		        
     // for-each문으로 캐릭터별 공격력 출력
        for (Character character : characters) {
            System.out.println(character.getClass().getSimpleName() + ": " + character.attack(basepower));
        }
        
        scan.close();
		    }
		}



