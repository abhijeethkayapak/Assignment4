package Task;

import java.util.Scanner;

public class Task3 {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int firstElement = arr[0];
        int count = 0;
        
        for (int i = 1; i < n; i++) {
            if (arr[i] > firstElement) {
                count++;
            }
        }

        System.out.println(count);

        sc.close();
    }
}
