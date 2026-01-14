package Chapter08;

public class VegetableMain_02 {
    public static void main(String[] args) {
        Paprika obj = new Paprika();

        obj.Set2("야채", "여름", "파프리카");  // Set2로 수정
        obj.Disp1();
        
        obj.Set1("빨강", 4000, "빨강 파프리카");  // 4000을 int로 수정
        obj.Disp2();
        System.out.println("------------");
    }
}

