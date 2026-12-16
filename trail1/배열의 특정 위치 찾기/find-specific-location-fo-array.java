import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int sum_even = 0;
        int sum_mult3 = 0;
        int count = 0;

        int[] arr = new int[10];

        for(int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }
        
        for(int i = 0; i < 10; i++) {
            if((i+1) % 2 == 0) {
                sum_even += arr[i];
            }
            if((i+1) % 3 == 0) {
                sum_mult3 += arr[i];
                count++;
            }
        }
    

        double sum = (double)sum_mult3 / count;

        System.out.printf("%d %.1f", sum_even, sum);




    }
}