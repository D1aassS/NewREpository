import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        int a=scanner.nextInt();
        int[] arr = new int[a];
        for(int i = 0; i< a; i++){
            arr[i]=scanner.nextInt();
        }
        for (int i = 0; i < a-1; i++) {
            for (int j = 0; j < a-1- i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                }
            }
        }
        for(int i = 0; i< a; i++){
            System.out.print(arr[i]+" ");
        }
    }
}