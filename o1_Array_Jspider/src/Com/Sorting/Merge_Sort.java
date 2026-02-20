package Com.Sorting;
import java.util.Arrays;

public class Merge_Sort {

    public static void main(String[] args) {
        int[] a = {9,7,0,4,8,9,0,1};
        sort(a);
        System.out.println(Arrays.toString(a));
    }

    public static void sort(int[] a) {

        // if(a.length== 1) {                 // ❌ incomplete base condition
        //     return;                        // ❌ unreachable code
        // }

        if (a.length <= 1) {                 // ✅ correct base condition
            return;
        }

        // int [] left = new int(a.length/2); // ❌ wrong syntax
        int[] left = new int[a.length / 2];  // ✅ correct syntax

        // int [] right = new int (a.length-left.length); // ❌ wrong syntax
        int[] right = new int[a.length - left.length];  // ✅ correct syntax

        for (int i = 0; i < left.length; i++) {
            left[i] = a[i];
        }

        // for(int j = 0 ; j <right.length; j++) {        // ❌ wrong nesting
        //     right[j] = a[left.length + j];
        // }

        for (int j = 0; j < right.length; j++) {          // ✅ correct loop
            right[j] = a[left.length + j];
        }

        // sort(left);        // ❌ loop ke andar nahi hona chahiye
        // sort(right);
        // merge(left,right,a);

        sort(left);            // ✅ correct position
        sort(right);           // ✅ correct position
        merge(left, right, a); // ✅ correct position
    }

    // public static void merge(...) { }  // ❌ method ko method ke andar nahi likhte

    public static void merge(int[] a, int[] b, int[] c) { // ✅ correct place

        int i = 0, j = 0, k = 0;

        // while(i.length && j <b.length) {  // ❌ i.length invalid
        while (i < a.length && j < b.length) { // ✅ correct condition
            if (a[i] < b[j]) {
                c[k++] = a[i++];
            } else {
                c[k++] = b[j++];
            }
        }

        // while(i.<a.length)               // ❌ syntax error
        while (i < a.length) {              // ✅ correct
            c[k++] = a[i++];
        }

        while (j < b.length) {              // ✅ correct
            c[k++] = b[j++];
        }
    }
}
