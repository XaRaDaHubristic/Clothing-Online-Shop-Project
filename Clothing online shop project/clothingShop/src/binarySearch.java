public class binarySearch {

    public static int search(String[] arr, String target) {
        if (arr == null || target == null) {
            throw new IllegalArgumentException("Input cannot be null.");
        }

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int cmp = arr[mid].compareToIgnoreCase(target);

            if (cmp == 0) return mid;
            else if (cmp < 0) left = mid + 1;
            else right = mid - 1;
        }

        return -1;
    }

    public static boolean isSorted(String[] arr) {
        if (arr == null) return false;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1].compareToIgnoreCase(arr[i]) > 0) {
                return false;
            }
        }
        return true;
    }

    public static int safeSearch(String[] arr, String target) {
        if (!isSorted(arr)) {
            throw new IllegalArgumentException("Array must be sorted.");
        }
        return search(arr, target);
    }
}
