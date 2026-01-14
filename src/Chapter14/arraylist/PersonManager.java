package Chapter14.arraylist;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class PersonManager {

    private Person p;

	public void personMgr() {

        Scanner scan = new Scanner(System.in);
        ArrayList<Person> personarr = new ArrayList<>();

        while (true) {
            System.out.print("(1)회원가입 (2)정보삭제 (3)정보검색 (4)종료 : ");
            int select = scan.nextInt();
            scan.nextLine(); // 엔터 제거

            switch (select) {

                case 1: { // 회원가입`
                    System.out.print("이름: ");
                    String name = scan.nextLine();

                    System.out.print("나이: ");
                    int age = scan.nextInt();
                    scan.nextLine();

                    System.out.println("회원가입 완료");
                    break;
                }

                case 2: { // 정보 삭제 (이름으로)
                	System.out.println("---정보를 삭제합니다--");
    				System.out.print("탈퇴회원 이름: ");
    				String name = scan.next();
    				
    				for(int i=0;i<personarr.size();i++) {
    					if(personarr.get(i).getName().equals(name)) {
    						personarr.remove(i);
    						System.out.println(name+"님의 정보가 삭제되었습니다.");
    						break;
                        }else {
                        	if(i == personarr.size()) {
                        		System.out.println(name+"님의 정보가 삭제되었습니다.");
                        	}//if
                        }//if
                    }//for
    				break;
                }

                case 3: { // 정보 검색
                	System.out.println("---정보를 출력합니다---");
                }
                   Iterator<Person> it = personarr.iterator();
                   
                   while(it.hasNext()) {
                	   p = it.next();
                	   System.out.println("이름: "+p.getName());
                	   System.out.println("나이: "+p.getAge());
                	   System.out.println("-----------------");
                   }    
                    
                default:
                	System.out.println("프로그램 종료");
                	return;
                    
                

                case 4: { // 종료
                    System.out.println("프로그램 종료");
                    scan.close();
                    return;
                }
                   
            }
        }
    }
}

