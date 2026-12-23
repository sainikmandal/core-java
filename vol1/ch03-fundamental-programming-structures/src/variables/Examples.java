package variables;

import java.util.Locale;

public class Examples {
    public static void main(String[] args) {
        int vacationDays = 0;
        System.out.println(vacationDays);

        vacationDays = 12;
        System.out.printf("Updated vacation days: %d\n", vacationDays);


        double salary = 27000;
        double gymFee = 600;
        final String name = "Sainik";
        String greeting = String.format(Locale.ROOT,
            "Hello %s, Your base salary is %.2f, your gym fee is %.2f, your in-hand is %.2f",
            name, salary, gymFee, salary - gymFee);

        System.out.println(addRupeeSigns(greeting));
    }

    private static String addRupeeSigns(String text) {
        return text.replaceAll("\\d*\\.\\d+", "$0\u20B9");
    }
}
