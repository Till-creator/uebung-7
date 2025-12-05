package h2;

import java.util.Arrays;

public class H2_main {

    public static int[] change(int[] a, int[] b, int start, int end) {

        if (end <= start) {

            return new int[0];
        }

        if (Arrays.compare(a, b) != 0) {

            return Arrays.copyOfRange(a, 0, a.length);
        } else {

            Arrays.sort(a);

            return Arrays.copyOfRange(a, start, end);
        }
    }

    public static void main(String[] args) {

        int[] a1 = {2, 7, 1, 9};
        int[] b1 = {5, 6, 7};
        int[] r1 = change(a1, b1, 2, 4);
        System.out.println(Arrays.toString(r1));

        int[] a2 = {2, 7, 1, 9};
        int[] b2 = {2, 7, 1, 9};
        int[] r2 = change(a2, b2, 2, 4);
        System.out.println(Arrays.toString(r2));

        int[] a3 = {2, 7, 1, 9};
        int[] b3 = {2, 7, 1, 9};
        int[] r3 = change(a3, b3, 3, 2);
        System.out.println(Arrays.toString(r3));
    }
}
