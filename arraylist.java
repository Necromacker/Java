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

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(8);
        list.add(6);
        list.add(2);
        list.add(5);
        list.add(4);
        list.add(8);
        list.add(3);
        list.add(7);

        System.out.println(maxwater(list));
    }

}
