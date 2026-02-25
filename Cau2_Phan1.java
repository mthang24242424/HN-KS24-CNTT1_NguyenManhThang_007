import java.util.Scanner;

public class Cau2_Phan1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        System.out.println("Nhập số lượng phần tử: ");
        n = sc.nextInt();

        if (n <= 0 || n > 100) {
            System.out.println("Số lượng phần tử ko hợp lệ");
            return;
        }

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.printf("arr[%d] = ", i);
            arr[i] = sc.nextInt();
        }

        int[] kq = new int[n];
        int size = 0;

        for (int i = 0; i < n; i++) {
            boolean check = false;
            for (int j = 0; j < size; j++) {
                if (arr[i] == kq[j]) {
                    check = true;
                    break;
                }
            }
            if (!check) {
                kq[size++] = arr[i];
            }
        }

        System.out.println("Mảng sau khi bỏ trùng lặp:");
        for (int i = 0; i < size; i++) {
            System.out.print(kq[i] + " ");
        }
    }
}