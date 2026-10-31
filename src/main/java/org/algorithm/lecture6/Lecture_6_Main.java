package org.algorithm.lecture6;

public class Lecture_6_Main {

    static void main() {
        int number = 5;
        long result = Lecture_6.factorial(number);

        StringBuilder expression = new StringBuilder();
        for (int i = number; i > 0; i--) {
            expression.append(i);
            if (i > 1) {
                expression.append(" * ");
            }
        }
        System.out.println(number + "! = " + expression + " = " + result);
    }

}
