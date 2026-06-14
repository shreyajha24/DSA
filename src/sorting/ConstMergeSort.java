package sorting;

public class ConstMergeSort {
    class Solution {
        static void mergeSort(int[] arr, int l, int r) {
            if (l >= r) return;
            int mid = l + (r - l) / 2;
            mergeSort(arr, l, mid);
            mergeSort(arr, mid + 1, r);
            merge(arr, l, mid, r);
        }
        static void merge(int[] arr, int l, int mid, int r) {
            int start1 = l;
            int start2 = mid + 1;
            // already sorted
            if (arr[mid] <= arr[start2]) {
                return;
            }
            while (start1 <= mid && start2 <= r) {
                if (arr[start1] <= arr[start2]) {
                    start1++;
                } else {
                    int value = arr[start2];
                    int index = start2;
                    while (index > start1) {
                        arr[index] = arr[index - 1];
                        index--;
                    }
                    arr[start1] = value;
                    start1++;
                    mid++;
                    start2++;
                }
            }
        }
        public static void main(String[] args) {
            int[] arr = {5, 2, 4, 1, 3};
            mergeSort(arr, 0, arr.length - 1);
            for (int num : arr) {
                System.out.print(num + " ");
            }
        }
    }
}
