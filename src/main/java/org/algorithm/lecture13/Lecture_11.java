package org.algorithm.lecture13;

/**
 * Головний клас: кожен приклад запускається окремо.
 * Щоб запустити тільки один приклад - закоментуйте інші рядки.
 */
public class Lecture_11 {

    static void main() {
        System.out.println("--- forEach ---");
        BasicStreamExamples.forEachExample();

        System.out.println("--- filter ---");
        BasicStreamExamples.filterExample();

        System.out.println("--- map ---");
        BasicStreamExamples.mapExample();

        System.out.println("--- sorted ---");
        BasicStreamExamples.sortedExample();

        System.out.println("--- distinct ---");
        BasicStreamExamples.distinctExample();

        System.out.println("--- count ---");
        ResultStreamExamples.countExample();

        System.out.println("--- sum ---");
        ResultStreamExamples.sumExample();

        System.out.println("--- findFirst ---");
        ResultStreamExamples.findFirstExample();

        System.out.println("--- anyMatch ---");
        ResultStreamExamples.anyMatchExample();

        System.out.println("--- joining ---");
        ResultStreamExamples.joiningExample();
    }
}
