package array;

import java.util.Arrays;

public class DeclareArrays {
    public static void main(String[] args) {
        // EXERCISE: Declare different types of arrays and print each with Arrays.toString (or Arrays.deepToString for 2D).
        // 1. int[] with new and a length of 5. Print it and note the default values.
        // 2. double[] with an initializer list of 3 values.
        // 3. String[] with new and a length of 3. Print it and note the default values.
        // 4. boolean[] with new and a length of 2. Print it and note the default values.
        // 5. char[] holding the letters of your name. Print it with Arrays.toString and with System.out.println(char[]), and compare.
        // 6. Declare an int array using the C-style form, int nums[], and explain in a comment why int[] nums is preferred.
        // 7. A 2D int[][] with 3 rows and 4 columns using new. Fill it so that each cell is row * col, then print it.
        // 8. A ragged int[][] with 3 rows where row i has i + 1 columns. Print it.
        // 9. An anonymous array: pass new int[] {1, 2, 3} directly to a call such as System.out.println(Arrays.toString(...)) without a variable.
        // 10. Print the length of every array above using .length (and .length() is for Strings, not arrays: note the difference).
        // Write your code below this line.
        int[] integers = new int[5];
        System.out.println("Default int values: " + Arrays.toString(integers));

        double[] decimals = {1.5, 2.5, 3.5};
        System.out.println("double values: " + Arrays.toString(decimals));

        String[] strings = new String[3];
        System.out.println("Default String values: " + Arrays.toString(strings));

        boolean[] flags = new boolean[2];
        System.out.println("Default boolean values: " + Arrays.toString(flags));

        char[] name = {'S', 'a', 'i', 'n', 'i', 'k'};
        System.out.println(Arrays.toString(name)); // Prints each character in a list.
        System.out.println(name); // Prints the characters together as Sainik.

        // Prefer int[] nums because the brackets belong with the array type.
        int nums[] = {1, 2, 3};
        System.out.println("C-style int array: " + Arrays.toString(nums));

        int[][] grid = new int[3][4];
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                grid[row][col] = row * col;
            }
        }
        System.out.println("2D array: " + Arrays.deepToString(grid));

        int[][] ragged = new int[3][];
        for (int row = 0; row < ragged.length; row++) {
            ragged[row] = new int[row + 1];
        }
        System.out.println("Ragged array: " + Arrays.deepToString(ragged));

        printAnonymousArray(new int[] {1, 2, 3});

        // Arrays use the .length field. Strings use the .length() method.
        System.out.println("integers length: " + integers.length);
        System.out.println("decimals length: " + decimals.length);
        System.out.println("strings length: " + strings.length);
        System.out.println("flags length: " + flags.length);
        System.out.println("name length: " + name.length);
        System.out.println("nums length: " + nums.length);
        System.out.println("grid length: " + grid.length);
        for (int row = 0; row < grid.length; row++) {
            System.out.println("grid row " + row + " length: " + grid[row].length);
        }
        System.out.println("ragged length: " + ragged.length);
        for (int row = 0; row < ragged.length; row++) {
            System.out.println("ragged row " + row + " length: " + ragged[row].length);
        }
    }

    private static void printAnonymousArray(int[] values) {
        System.out.println("Anonymous array: " + Arrays.toString(values));
        System.out.println("Anonymous array length: " + values.length);
    }
}
