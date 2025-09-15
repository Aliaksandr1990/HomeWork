package by.itStep.hw1;

import java.util.Scanner;

public class VowelConstantTask {

    /*
    Пользователь вводит английскую букву. Вывести в консоль – гласная эта буква или согласная.
    Выполнить это задание при помощи операторов if, а потом при помощи switch. Сравнить оба решения.*/

    public void vowelOrConstantIf() {
        System.out.println("Enter character");
        Scanner scanner = new Scanner(System.in);
        char let = scanner.next().toLowerCase().charAt(0);

        if (let == 'e' || let == 'y' || let == 'u' || let == 'i' || let == 'o' || let == 'a') {
            System.out.println("VOWEL");
        } else {
            System.out.println("CONSTANT");
        }


    }
}
