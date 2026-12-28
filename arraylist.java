import java.util.*;

public class arraylist {

    public static void swapping(ArrayList<Integer> list, int ind1, int ind2) {
        int temp = list.get(ind1);
        list.set(ind1, list.get(ind2));
        list.set(ind2, temp);
    }

    public static int maxwater(ArrayList<Integer> list) {
        int lp = 0;
        int rp = list.size() - 1;
        int maxwater = 0;

        while (lp < rp) {
            int width = rp - lp;
            int height = Math.min(list.get(lp), list.get(rp));
            int currwater = width * height;
            maxwater = Math.max(currwater, maxwater);
            if (lp < rp) {
                lp++;
            } else {
                rp--;
            }
        }

        return maxwater;
    }

    public static boolean pairsum(ArrayList<Integer> list, int target) {
        int lp = 0;
        int rp = list.size() - 1;
        while (lp != rp) {
            int sum = list.get(lp) + list.get(rp);
            if (sum == target) {
                return true;
            } else if (sum < target) {
                lp++;
            } else {
                rp--;
            }
        }
        return false;
    }

    public static boolean pairsum2(ArrayList<Integer> list, int target) {
        int bp = -1;
        int n = list.size();

        for (int i = 0; i < n - 1; i++) {
            if (list.get(i) > list.get(i + 1)) {
                bp = i;
                break;
            }
        }

        int lp = (bp + 1) % n;
        int rp = bp;

        while (lp != rp) {

            int sum = list.get(lp) + list.get(rp);
            if (sum == target) {
                return true;
            } else if (sum < target) {
                lp = (lp + 1) % n;
            } else {
                rp = (rp + n - 1) % n;
            }
        }
        return false;
    }

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(7);
        list.add(8);
        list.add(9);
        list.add(10);

        System.out.println(pairsum2(list, 13));
    }

}
