public class recursion {

    // Pairing Problem
    public static int friends(int n) {
        if (n == 1 || n == 2) {
            return n;
        }
        int fm1 = friends(n - 1);
        int fm2 = friends(n - 2);
        int pairs = (n - 1) * fm2;

        int total = fm1 + pairs;
        return total;

    }

    // Remove Duplicates
    public static void Remove_Duplicates(String str, int idx, StringBuilder output, boolean character[]) {
        if (idx == str.length()) {
            System.out.println(output);
            return;
        }

        if (character[(str.charAt(idx)) - 'a'] == true) {
            Remove_Duplicates(str, idx + 1, output, character);
        } else {
            character[(str.charAt(idx)) - 'a'] = true;
            Remove_Duplicates(str, idx + 1, output.append(str.charAt(idx)), character);
        }
    }

    // Print x power n
    public static int xpn(int x, int n) {
        if (n == 1) {
            return x;
        }
        return (x * xpn(x, n - 1));
    }

    // check if array is sorted
    public static boolean sorted(int arr[], int i) {
        if (i == arr.length - 1) {
            return true;
        }
        if (arr[i] > arr[i + 1]) {
            return false;
        }
        return (sorted(arr, i + 1));
    }

    // correct way (time complexity - 2**n)
    public static int febo(int i) {
        if (i == 1) {
            return 1;
        }
        if (i == 0) {
            return 0;
        }
        int feb1 = febo(i - 1);
        int feb2 = febo(i - 2);
        int feb3 = feb1 + feb2;
        return feb3;
    }

    public static int sumofn(int i) {
        if (i == 1) {
            return (1);
        }
        return (i + sumofn(i - 1));

    }

    public static int factorial(int i) {
        if (i == 1) {
            return (1);
        }
        return (i * factorial(i - 1));

    }

    public static void increasing(int i) {
        if (i == 0) {
            System.out.println(i);
            return;
        }
        increasing(i - 1);
        System.out.println(i);
    }

    public static void decreasing(int i) {
        if (i >= 0) {
            System.out.println(i);
            decreasing(i - 1);
        }

    }

    public static void main(String[] args) {
        StringBuilder output = new StringBuilder("");
        System.out.println(friends(3));
    }
}
