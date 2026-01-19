package Chapter17;

import java.io.FileOutputStream;

public class FileOutputStreamMain_5 {

	public static void main(String[] args) {
		
		// 파일 경로 설정
		String filePath = "outputstream.txt";

		// FileOutputStream: 데이터 쓰기
		try(FileOutputStream fos = new FileOutputStream(filePath)) {
			
		    int byteData;
		    System.out.println("파일 내용");
		    
		    while(byteData=fis.read() !=-1) {
			System.out.println((char)byteData);
			} 
		}catch (Exception e) {
			e.printStackTrace();
			System.out.println("파일 쓰는 도중 오류 발생: "+e.getMessage());
		}
	}

}
