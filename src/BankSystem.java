import java.util.Scanner;
import java.util.ArrayList;

public class BankSystem {
    public static int lastId = 0;
    public static boolean exit = false;
    public static ArrayList<BankAccount> accounts = new ArrayList<BankAccount>();

    public static void main(String[] args) {
        System.out.println("Добро пожаловать в банковскую систему!");
        displayOption();

        do {
            System.out.print("Введите номер опции: ");

            try {
                String[] input = getInput().split(" ");
                int optionIndex = Integer.parseInt(input[0])-1;
                String[] finalInput = deleteFirstElementOfInput(input);
                Options.values()[optionIndex].execute(finalInput);
            }
            catch(Exception e) {
                System.out.println("Неверный ввод");
            }
        } while(!exit);
    }

    public static void displayOption() {
        for (int i = 0; i < Options.values().length; i++) {
            Options op = Options.values()[i];
            System.out.printf("%d. %s - %s\n", i+1, op.getName(), op.getDescription());
        }
    }

    public static String getInput() {
        Scanner in = new Scanner(System.in);
        return in.nextLine();
    }

    public static void killProgram() {
        exit = true;
    }

    public static String[] deleteFirstElementOfInput(String[] input) {
        String[] newInput = new String[input.length-1];

        for (int i = 0; i < newInput.length; i++) {
            newInput[i] = input[i+1];
        }

        return newInput;
    }
}
