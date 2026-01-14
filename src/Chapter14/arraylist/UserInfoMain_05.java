package Chapter14.arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class UserInfoMain_05 {

    public static void main(String[] args) {

        ArrayList<UserInfo> arr = new ArrayList<>();
        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.print("아이디 생성(exit 입력 시 종료): ");
            String id = scan.nextLine();

            // exit 입력 시 종료
            if (id.equalsIgnoreCase("exit")) {
                System.out.println("프로그램 종료");
                break;
            }

            System.out.print("패스워드 입력: ");
            String pw = scan.nextLine();

            UserInfo user = new UserInfo(id, pw);
            arr.add(user);

            System.out.println("회원가입 완료");
            System.out.println("--------------------");
        }

        scan.close();
    }
}
