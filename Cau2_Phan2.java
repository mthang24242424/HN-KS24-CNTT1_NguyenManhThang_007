import java.util.Scanner;

public class Cau2_Phan2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhập số lượng phần tử: ");
        int n = sc.nextInt();

        if (n <= 0 || n > 100) {
            System.out.println("Số lượng phần tử không hợp lệ");
            return;
        }

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("arr[" + i + "] = ");
            arr[i] = sc.nextInt();
        }

        int maxLen = 1;
        int currLen = 1;
        int endIndex = 0;

        for (int i = 1; i < n; i++) {
            if (arr[i] > arr[i - 1]) {
                currLen++;
                if (currLen > maxLen) {
                    maxLen = currLen;
                    endIndex = i;
                }
            } else {
                currLen = 1;
            }
        }

        System.out.println("Độ dài: " + maxLen);
        System.out.print("Dãy phần tử tăng liên tiếp dài nhất: ");
        for (int i = endIndex - maxLen + 1; i <= endIndex; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}