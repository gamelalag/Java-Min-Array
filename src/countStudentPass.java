import java.util.Scanner;

public class countStudentPass {
    static void main(String[] args) {
        int size;
        int [] array;
        Scanner scanner = new Scanner(System.in);
        do{
            System.out.println("Enter a size :");
            size = scanner.nextInt();
            if(size>30)
                System.out.println("Nhap lai:");
        }while (size>30);
        array = new int[size];
        for(int i=0;i<size;i++){
            System.out.println("Nhập điểm cho học sinh " + (i+1));
            array[i] = scanner.nextInt();
        }
        int count=0;
        for(int j =0;j<array.length;j++){
            System.out.println(array[j] +"\t");
            if(array[j] >=5&array[j]<=10){
                count++;
            }
            System.out.println("So luong thi sinh do la :"+ count);
        }
    }
}
