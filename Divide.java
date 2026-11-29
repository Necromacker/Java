public class Divide {

    // Quick Sort
    public static void Quicksort(int arr[], int si, int ei) {
        if (si >= ei) {
            return;
        }
        int pivot = arr[ei];
        int j = si;
        for (int i = si; i < ei; i++) {
            if (arr[i] < pivot) {
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
                j++;
            }
        }
        int temp = arr[j];
        arr[j] = arr[ei];
        arr[ei] = temp;
        Quicksort(arr, si, j - 1);
        Quicksort(arr, j + 1, ei);
    }

    // Print Array
    public static void PrintArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    // Merge Sort
    public static void mergeSort(int arr[], int si, int ei) {
        if (si >= ei) {
            return;
        }
        int mid = si + (ei - si) / 2;
        mergeSort(arr, si, mid);
        mergeSort(arr, mid + 1, ei);
        merge(arr, si, mid, ei);
    }

    public static void merge(int arr[], int si, int mid, int ei) {
        int temp[] = new int[ei - si + 1];
        int i = si;
        int j = mid + 1;
        int k = 0;
        while (i <= mid && j <= ei) {
            if (arr[i] < arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= ei) {
            temp[k++] = arr[j++];
        }
        for (k = 0, i = si; k < temp.length; k++, i++) {
            arr[i] = temp[k];
        }
    }

    // Sorted Rotated array
    public static int Rotated(int arr[], int si, int ei, int target) {
        int mid = (si + ei) / 2;
        if (arr[mid] == target) {
            return mid;
        }
        if (arr[si] <= arr[mid]) {
            if (arr[si] <= target && target <= arr[mid]) {
                return Rotated(arr, si, mid - 1, target);
            } else {
                return Rotated(arr, mid + 1, ei, target);
            }
        } else {
            if (arr[mid] < target && target <= arr[ei]) {
                return Rotated(arr, mid + 1, ei, target);
            } else {
                return Rotated(arr, si, mid - 1, target);
            }
        }
    }

    public static void main(String args[]) {
        int arr[] = { 4, 5, 6, 7, 0, 1, 2 };
        System.out.println(Rotated(arr, 0, arr.length - 1, 2));
    }
}