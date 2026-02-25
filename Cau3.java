import java.util.Scanner;

public class Cau3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhập chuỗi thứ 1:");
        String str1 = sc.nextLine();

        System.out.println("Nhập chuỗi thứ 2:");
        String str2 = sc.nextLine();

        if (str1.length() != str2.length()) {
            System.out.println("Ko phải chuỗi anagram");
            return;
        }

        int[] count = new int[26];

        for (int i = 0; i < str1.length(); i++) {
            count[str1.charAt(i) - 'a']++;
            count[str2.charAt(i) - 'a']--;
        }

        boolean anagram = true;
        for (int i = 0; i < 26; i++) {
            if (count[i] != 0) {
                anagram = false;
                break;
            }
        }

        if (anagram) {
            System.out.println("Đây là chuỗi anagarm");
        } else {
            System.out.println("Ko phải chuỗi anagram");
        }
    }
}