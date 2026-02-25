import java.util.Scanner;

public class Cau1_Phan1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập chuỗi bất kỳ:");
        String str = scanner.nextLine();

        String[] words = str.trim().split("\\s+");
        StringBuilder normalized = new StringBuilder();

        for (String word : words) {
            if (word.length() > 0) {
                normalized.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
            }
        }

        System.out.println("Chuỗi sau khi chuẩn hóa: " + normalized.toString().trim());
    }
}