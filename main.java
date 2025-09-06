import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PasswordChecker checker = new PasswordChecker();

        try {
            System.out.println("Введите минимальную длину пароля ");
            int minLength = Integer.parseInt(sc.nextLine());
            checker.setMinLength(minLength);

            System.out.println("Введите допустимое количество повторений ");
            int maxRepeats = Integer.parseInt(sc.nextLine());
            checker.setMaxRepeats(maxRepeats);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            while (true) {
                System.out.print("Введите пароль или end");
                String password = sc.nextLine();
                if("end".equals(password)) {
                    break;
                }
                System.out.println(checker.verify(password) ? "Подходит" : "Не подходит"  );
            }

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
         
    }
}
