import java.util.ArrayList;
import java.util.Scanner;
public class ArrayLists {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        // list.add(1);
        // list.add(5);
        // list.add(7);
        // list.add(3);
        // list.add(8);
        // list.add(2);
        // list.add(3);
        // int index=list.indexOf(7);
        // System.out.println(list);
        // if(index!=-1){
        //     System.out.println("Number 7 found at index: "+index);
        // }
        // else System.out.println("Number 7 not found in the list");
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size ");
        int n=sc.nextInt();
        System.out.println("enter elements :");
        for(int i=0;i<n;i++){
            int num=sc.nextInt();
            if(num>=1 && num<=50){
                list.add(num);
            }else System.out.println("invalid input enter between 1 and 50");
        }
        list.removeIf(x -> x>25);
        System.out.println("list after removing values greater that 15 "+list);
    }
    
}
