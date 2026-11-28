package org.algorithm.lecture13;

import java.util.List;

/**
 * Перші кроки зі Stream API: forEach, filter, map, sorted, distinct.
 */
public class BasicStreamExamples {

    // forEach - виконати дію для кожного елемента
    public static void forEachExample() {
        List<String> names = List.of("Anna", "Bohdan", "Iryna");

        names.stream()
                .forEach(name -> System.out.println(name));
    }

    // filter - залишити тільки ті елементи, що відповідають умові
    public static void filterExample() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .toList();

        System.out.println("Парні числа: " + evenNumbers);
    }

    // map - перетворити кожен елемент
    public static void mapExample() {
        List<String> names = List.of("anna", "bohdan", "iryna");

        List<String> upperNames = names.stream()
                .map(name -> name.toUpperCase())
                .toList();

        System.out.println("Великими літерами: " + upperNames);
    }

    // sorted - відсортувати елементи
    public static void sortedExample() {
        List<Integer> numbers = List.of(5, 2, 8, 1, 9);

        List<Integer> sortedNumbers = numbers.stream()
                .sorted()
                .toList();

        System.out.println("Відсортовані: " + sortedNumbers);
    }

    // distinct - прибрати дублікати
    public static void distinctExample() {
        List<Integer> numbers = List.of(1, 2, 2, 3, 3, 3);

        List<Integer> uniqueNumbers = numbers.stream()
                .distinct()
                .toList();

        System.out.println("Без дублікатів: " + uniqueNumbers);
    }
}
