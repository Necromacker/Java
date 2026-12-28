import java.util.*;

public class arraylist {

    public static void swapping(ArrayList<Integer> list, int ind1, int ind2) {
        int temp = list.get(ind1);
        list.set(ind1, list.get(ind2));
        list.set(ind2, temp);
    }

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> mainlist = new ArrayList<>();

        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);

        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(3);
        list1.add(4);
        list1.add(5);

        mainlist.add(list);
        mainlist.add(list1);

        System.out.println(mainlist);
    }

}
