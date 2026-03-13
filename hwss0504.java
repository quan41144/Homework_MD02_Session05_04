import java.util.Random;
import java.util.Scanner;

public class hwss0504 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số nguyên n = ");
        int n = sc.nextInt();
        String str = "";
        for (char i = 'a'; i <= 'z'; i++) str += i;
        for (char i = 'A'; i <= 'Z'; i++) str += i;
        for (char i = '0'; i <= '9'; i++) str += i;
        Random random = new Random();
        StringBuilder sb = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            sb.append(str.charAt(random.nextInt(str.length())));
        }
        System.out.println(sb.toString());
    }
}
