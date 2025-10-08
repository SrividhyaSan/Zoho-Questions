import java.util.Arrays;

public class FromArrayLikeWavw {
//    A wave form array is an arrangement where:
//
//    Elements at even indices are greater than or equal to their adjacent elements.
//
//    Elements at odd indices are less than or equal to their adjacent elements.
//
//    In other words:    a[0] >= a[1] <= a[2] >= a[3] <= a[4] ...

    public static void main(String[] args) {
        int a[] = {2, 4, 6, 8, 10, 20, 10, 5, 6, 3, 2, 20, 100, 80}; //2,4,6,8,10,20
        for (int i = 0; i < a.length - 1; i++) {
            if (i % 2 == 0) {
                if (a[i] < a[i + 1]) {
                    Swap(a, i, i + 1);
                }
            } else {
                if (a[i] > a[i + 1]) {
                    Swap(a, i, i + 1);
                }
            }
        }
        System.out.println(Arrays.toString(a));
    }

    private static void Swap(int[] a, int i, int i1) {
        int temp = a[i];
        a[i] = a[i1];
        a[i1] = temp;
    }
}

