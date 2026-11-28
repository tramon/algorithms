package org.algorithm.lecture13;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Як отримати результат зі стріму: count, sum, findFirst, anyMatch, collect.
 */
public class ResultStreamExamples {

    // count - порахувати кількість елементів
    public static void countExample() {
        List<String> names = List.of("Anna", "Bohdan", "Andrii");

        long count = names.stream()
                .filter(name -> name.startsWith("A"))
                .count();

        System.out.println("Імен на літеру A: " + count);
    }

    // sum - порахувати суму чисел
    public static void sumExample() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        int sum = numbers.stream()
                .mapToInt(n -> n)
                .sum();

        System.out.println("Сума: " + sum);
    }

    // findFirst - знайти перший елемент (його може і не бути, тому Optional)
    public static void findFirstExample() {
        List<Integer> numbers = List.of(3, 7, 12, 20);

        Optional<Integer> first = numbers.stream()
                .filter(n -> n > 10)
                .findFirst();

        first.ifPresent(n -> System.out.println("Перше число більше 10: " + n));
    }

    // anyMatch - чи є хоча б один елемент, що відповідає умові
    public static void anyMatchExample() {
        List<Integer> numbers = List.of(1, 3, 5, 7);

        boolean hasEven = numbers.stream()
                .anyMatch(n -> n % 2 == 0);

        System.out.println("Є парні числа: " + hasEven);
    }

    // collect - зібрати елементи, наприклад в один рядок
    public static void joiningExample() {
        List<String> words = List.of("Java", "Stream", "API");

        String text = words.stream()
                .collect(Collectors.joining(" "));

        System.out.println(text);
    }
}
