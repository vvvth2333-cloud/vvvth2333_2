package Chapter17;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class BufferedReaderWriterMain_03 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("파일에 저장할 내용을 입력하세요: ");
        String content = scan.nextLine();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"));
             BufferedReader reader = new BufferedReader(new FileReader("output.txt"))) {

            // 파일에 쓰기
            writer.write(content);
            writer.newLine();
            System.out.println("내용이 파일에 저장되었습니다.");

            // 파일에서 읽기
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("읽은 내용: " + line);
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("파일 처리 중 오류 발생: " + e.getMessage());
        } finally {
            scan.close();
        }
    }
}
