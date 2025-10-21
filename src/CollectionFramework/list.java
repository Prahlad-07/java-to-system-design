package CollectionFramework;
import  java.util.*;

import static javax.swing.UIManager.get;

public class list {
    /*
    store elements in ordered format-->
    duplicate allowed
     */
    public static void main(String[] args) {
         /*
    store elements in ordered format-->
    duplicate allowed
         */
        List<Integer>arr = new ArrayList<>();
    /*
    Arraylist-->it can increase the size dynamically;
     */
        ArrayList<Integer>brr = new ArrayList<>(11);
        arr.add(8);
        brr.add(1);
        brr.add(3);
        brr.add(55);
        brr.add(54);
        brr.add(823);
        brr.add(856);
//        for(int i = 1;  i < brr.size(); i++){
//            System.out.println(brr.get(i));
//        }

        brr.add(1, 10);
        brr.set(4,23);
        for(int x : brr){
            System.out.println(x);
        }
       //can be modified-->
        List<String>str = Arrays.asList("Prahlad", "Sonal", "Love");
        str.set(0, "gola");
        System.out.println(str.get(0));
        //can not be modified
        List<Integer>a = List.of(1,3,4,5,5);
//        a.add(9);
        int val = a.get(0);

        Objects[]obj = (Objects[]) str.toArray();
        System.out.println(obj);

    }

}
