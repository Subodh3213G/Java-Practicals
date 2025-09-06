public class GenericBinarySearch {

    // Generic binary search method
    public static <E extends Comparable<E>> int binarySearch(E[] list, E key) {
        int low = 0;
        int high = list.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            E midVal = list[mid];

            int cmp = key.compareTo(midVal);
            if (cmp < 0) {
                high = mid - 1;
            } else if (cmp > 0) {
                low = mid + 1;
            } else {
                return mid; // key found
            }
        }

        return -1; // key not found
    }

    public static void main(String[] args) {
        Integer[] numbers = {1, 3, 5, 7, 9, 11, 13, 15};
        String[] words = {"apple", "banana", "cherry", "date", "fig", "grape"};

        int index1 = binarySearch(numbers, 7);
        int index2 = binarySearch(words, "cherry");
        int index3 = binarySearch(words, "mango");

        System.out.println("Index of 7: " + index1);           // Output: 3
        System.out.println("Index of 'cherry': " + index2);    // Output: 2
        System.out.println("Index of 'mango': " + index3);     // Output: -1
    }
}
