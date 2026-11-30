public class ArrayOperations {

    // second largest
    static int secondLargest(int[] arr) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int value : arr) {
            if (value > largest) {
                secondLargest = largest;
                largest = value;
            } else if (value > secondLargest && value != largest) secondLargest = value;
        }

        return secondLargest;
    }

    // check if sorted
    static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) if (arr[i] < arr[i - 1]) return false;
        return true;
    }

    // count pairs with sum
    static int countPairs(int[] arr, int target) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++)
                if (arr[i] + arr[j] == target) count++;
        }
        return count;
    }

    // shift left
    static void shiftLeft(int[] arr, int pos) {
        int n = arr.length;
        pos = pos % n;
        int[] temp = new int[n];
        for (int i = 0; i < n; i++) temp[i] = arr[(i + pos) % n];
        for (int i = 0; i < n; i++) arr[i] = temp[i];
    }

    // find missing number
    static int findMissing(int[] arr, int n) {
        int expected = n * (n + 1) / 2;
        int actual = 0;
        for (int value : arr) actual += value;
        return expected - actual;
    }

    // remove duplicates from sorted
    static int removeDuplicates(int[] arr) {
        if (arr.length == 0) return 0;
        int uniqueIndex = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[uniqueIndex]) {
                uniqueIndex++;
                arr[uniqueIndex] = arr[i];
            }
        }
        return uniqueIndex + 1;
    }

    // print array
    static void printArray(int[] arr) {
        for (int value : arr) System.out.print(value + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] a = {12, 35, 1, 10, 34};
        System.out.println("second largest: " + secondLargest(a));

        int[] b = {10, 20, 30};
        int[] c = {10, 30, 20};
        System.out.println("is sorted b: " + isSorted(b));
        System.out.println("is sorted c: " + isSorted(c));

        int[] d = {1, 5, 7, -1, 5};
        System.out.println("pairs with sum 6: " + countPairs(d, 6));

        int[] e = {1, 2, 3, 4, 5};
        System.out.print("before shift: ");
        printArray(e);
        shiftLeft(e, 2);
        System.out.print("after shift:  ");
        printArray(e);

        int[] f = {1, 2, 4, 5, 6};
        System.out.println("missing number: " + findMissing(f, 6));

        int[] g = {1, 1, 2, 2, 3, 4, 4, 5};
        int len = removeDuplicates(g);
        System.out.print("unique: ");
        for (int i = 0; i < len; i++) System.out.print(g[i] + " ");
        System.out.println();
    }
}
