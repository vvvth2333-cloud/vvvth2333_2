package Chapter17;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class ReadFromFileMain_02 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("파일 이름 입력: ");
        String fileName = scan.nextLine();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("파일 읽는 중 오류 발생: " + e.getMessage());
        } finally {
            scan.close();
        }

    } // main 끝
}
