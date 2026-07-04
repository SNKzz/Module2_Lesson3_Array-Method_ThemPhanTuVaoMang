
import java.util.Arrays;
import java.util.Scanner;

public class App {
    private static String[] add_item_into_array(int index, int value, int[] arr) {

        int[] arr_after = new int[arr.length +1];
        String result = "";
        String[] arr_result;
        int i =0;
        while (i < arr.length) {
            if(i == index) {
                result += value + "-";
                result += arr[i] + "-";
            } else {
                result += arr[i] + "-";
            }
            i++;
        }

        arr_result = result.split("-");
        return arr_result;
    }
    public static void main(String[] args) throws Exception {
       Scanner scanner = new Scanner(System.in);
       int[] numbers_1 = {0,1,2,3,4,5,6};
       int index;

       System.out.print("Nhap gia tri can them vao mang: ");
       int value = Integer.parseInt(scanner.nextLine());

       do {
         System.out.print("Nhap vao vi tri muon them gia tri " +value+ " vao mang: ");
         index = scanner.nextInt();
         if(index < 0 || index > numbers_1.length-1) {
            System.out.println("=> Vi tri nhap vao khong hop le !!");
         }
       } while (index < 0 || index > numbers_1.length-1);

       String[] numbers_2 = add_item_into_array(index, value, numbers_1);
       System.out.println("=> Mang ban dau: " +Arrays.toString(numbers_1));
       System.out.println("=> Mang sau khi them gia tri " +value+ " vao vi tri index = " +index+ ": " +Arrays.toString(numbers_2));
    }
}
