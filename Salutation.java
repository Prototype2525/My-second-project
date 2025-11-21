package roadciper.consoleinterlocutor;
import java.util.Scanner;


public class Salutation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Привет! Я простой бот");
        System.out.println("Как тебя зовут?");
        String name = sc.nextLine();
        System.out.println("Рад встрече, " + name + "!");
        System.out.println("Сколько тебе лет?");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.println("Ого, " + age + " лет! Мне всего 1 день :)");
        System.out.println("До свидания, " + name + "!");

        sc.close();




    }
}
