import java.util.Scanner;

public class Gioi1 {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());
        int sum = 0;
        n = Math.abs(n);

        do {
            int digit = n % 10;
            sum += digit;
            n = n / 10;
        } while (n > 0);
        // Đầu ra: Hiển thị tổng các chữ số của N
        System.out.printf("Tổng các chữ số là: %d\n", sum);


    }
}
