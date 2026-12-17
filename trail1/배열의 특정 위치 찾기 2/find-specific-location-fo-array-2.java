import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[10];
        int odd = 0;
        int even = 0;
        
        for(int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();

            if((i+1) % 2 == 0) {
                even += arr[i];
            }
            else {
                odd += arr[i];
            }

        }

        if(odd > even) {
            System.out.println(odd - even);
        }
        else System.out.println(even - odd);
    }
}