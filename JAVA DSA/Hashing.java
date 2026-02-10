import java.util.HashSet;
import java.util.Iterator;
public class Hashing {
    public static void main(String[] args) {
        //creation
        HashSet<Integer> set = new HashSet<>();
        //insert
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(1);
        //size
        System.out.println("size of the set is "+set.size());
        
        //search - contains
        if(set.contains(1)){
            System.out.println("set contains 1");
        }
        if(!set.contains(6)){
            System.out.println("does not contains");
        }
        //print all elements
        System.out.println(set);
        //delete
        //set.remove(1);
        if(!set.contains(1)){
            System.out.println("doesnot  contain 1 - we deleted");
        }

        //iterator no indexes for set so import iterartor
        Iterator it=set.iterator();
        //hasnext; next
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}
