import java.util.Scanner;

public class Cau1_Phan2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhập một chuỗi bất kì để kiểm tra:");
        String str = sc.nextLine();

        boolean check = true;

        if (str.contains(" ")) {
            check = false;
        }

        int viTriAt = str.indexOf("@");
        if (viTriAt == -1 || viTriAt != str.lastIndexOf("@")) {
            check = false;
        }

        if (viTriAt != -1) {
            String sauAt = str.substring(viTriAt + 1);
            if (!sauAt.contains(".")) {
                check = false;
            }
        }

        if (check) {
            System.out.println(" Chuỗi này là email hợp lệ");
        } else {
            System.out.println(" Chuỗi này ko phải email hợp lệ");
        }
    }
}