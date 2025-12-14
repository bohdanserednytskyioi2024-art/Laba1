import java.math.BigInteger;  
import java.util.Scanner;     

/**
 * Клас LucasNumber для обчислення числа Люка
 * Може обчислювати числа з від’ємним або нульовим індексом
 */
class LucasNumber {
    private int index;           // індекс числа Люка (може бути ≤ 0)
    private BigInteger value;    // значення числа Люка (BigInteger для великих чисел)

    /**
     * Конструктор класу
     * @param index індекс числа Люка
     */
    public LucasNumber(int index) {
        this.index = index;             // зберігаємо індекс
        this.value = computeLucas(index); // обчислюємо значення числа Люка
    }

    /**
     * Метод обчислює число Люка для заданого індексу
     * @param n індекс числа Люка (може бути від’ємним)
     * @return число Люка як BigInteger
     */
    private BigInteger computeLucas(int n) {
        BigInteger L0 = BigInteger.valueOf(2); // перше число Люка
        BigInteger L1 = BigInteger.valueOf(1); // друге число Люка

        // Якщо індекс 0 або 1, повертаємо відповідне число без циклів
        if (n == 0) return L0;
        if (n == 1) return L1;
        if (n == -1) return L1.negate(); // від’ємний індекс -1 → -L1

        int absN = Math.abs(n);          // беремо абсолютне значення індексу для обчислень
        BigInteger prev1 = L0;           // L0
        BigInteger prev2 = L1;           // L1
        BigInteger current = BigInteger.ZERO; // змінна для поточного числа

        // Ітеративне обчислення числа Люка (від 2 до absN)
        for (int i = 2; i <= absN; i++) {
            current = prev1.add(prev2);  // формула L_n = L_{n-1} + L_{n-2}
            prev1 = prev2;               // зсуваємо попередні числа
            prev2 = current;
        }

        // Для від’ємних індексів застосовуємо формулу: L_{-n} = (-1)^n * L_n
        if (n < 0 && absN % 2 != 0) {
            return current.negate();     // непарний від’ємний індекс → мінус
        } else {
            return current;              // додатній або парний від’ємний індекс → плюс
        }
    }

    /**
     * Повертає рядок для виводу числа Люка
     */
    public String toString() {
        return "L(" + index + ") = " + value;
    }
    public int getIndex() { 
    return index;   // гетер для поля index
}
    public BigInteger getValue() { 
    return value;   // гетер для поля value
}



}

/**
 * Головний клас програми
 */
public class Main {
    public static void main(String[] args) {
        int n;  // індекс, який вводить користувач

        // Перевірка: чи передано аргумент через командний рядок
        if (args.length > 0) {
            n = Integer.parseInt(args[0]); // читаємо число з args[0]
        } else {
            // Якщо аргумент не передано, зчитуємо з клавіатури
            Scanner sc = new Scanner(System.in);
            System.out.print("Введіть N (N ≤ 0): ");
            n = sc.nextInt();
        }

        // Перевірка умови завдання: N має бути ≤ 0
        if (n > 0) {
            System.out.println("Помилка: N має бути ≤ 0!");
            return; // завершення програми, якщо N > 0
        }

        System.out.println("Всі числа Люка від " + n + " до 0:");

        // Основний цикл: від N до 0
        for (int i = n; i <= 0; i++) {
            LucasNumber lucas = new LucasNumber(i); // створюємо об’єкт числа Люка
            System.out.println(lucas);             // виводимо число на екран
        }
        LucasNumber target = new LucasNumber(n);
        System.out.println("\nЧисло Люка для N = " + n + " дорівнює " + target.getValue());

    }
}
