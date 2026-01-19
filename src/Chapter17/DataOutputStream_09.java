package Chapter17;

import java.io.DataOutputStream;
import java.io.FileOutputStream;

public class DataOutputStream_09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String filepath = "datastream_output.dat";
		
		//DataOutputStream을 사용하여 기본형 데이터를 파일에 저장
		try(DataOutputStream dos=new DataOutputStream(new FileOutputStream(filepath))) {
			
			dos.readUTF("Hello, DataOutputStream!");
			dos.writeInt(123);
			dos.writeDouble(45.67);
			System.out.println("데이터가 파일에 성공적으로 저장되었습니다.");
			
		}catch (Exception e) {
			e.printStackTrace();
		}
try(DataOutputStream dis=new DataOutputStream(new FileOutputStream(filepath))) {
			
			String message = dis.readUTF();
			int number=dis.readInt();
			double decimal=dis.readDouble();
			System.out.println("파일에서 읽은 데이터: ");
			System.out.println("파일에서 읽은 데이터: ");
			System.out.println("파일에서 읽은 데이터: ");
			System.out.println("파일에서 읽은 데이터: ");
			
		}catch (Exception e) {
			e.printStackTrace();
	}
	
	}
}
