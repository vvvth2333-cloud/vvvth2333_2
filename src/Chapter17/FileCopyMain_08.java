package Chapter17;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class FileCopyMain_08 {

	public static void main(String[] args) {
		
		// 복사할 원본 파일
				String sourceFilePath = "source01.txt";
				// 버퍼 없이 복사할 파일
				String destFilePathWithoutBuffer = "dest_without_buffer.txt";
				// 버퍼를 사용하여 복사할 파일
				String destFilePathWithBuffer = "dest_with_buffer.txt";

				// 원본 파일 생성 코드(10MB의 데이터 생성)
				createTestFile(sourceFilePath, 1024 * 1024 * 10); // 10MB
		
	}// main
	
	public static void copyWithoutBuffer(String source, String dest) {
		
		try {
		}catch (Exception e) {
			System.err.println("파일 복사 중 오류 발생: " + e.getMessage());
		}
		
	}//copyWithoutBuffer
	
 //버퍼 사용하여 복사
   public static void copyWithBuffer(String source, String dest) {
	   BufferedInputStream bis = new BufferedInputStream(new FileInputStream(source));
		BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(dest));
	   
	   try {
	   }catch (Exception e) {
		   System.err.println("파일 복사 중 오류 발생: " + e.getMessage());   
	   }
   }
}
