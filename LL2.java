import java.util.*;


// Collection Framework

class LL2 {
   public static  void main(String args[]) {
       LinkedList<Integer>  list = new LinkedList <Integer>();
       list.add(10);
       list.add(8);
       list.add(1);
       list.add(11);
       // To check wether the element is present in the list or not
       System.out.println(list.contains(10));
       // To check index of  the element is present in the list
       System.out.println(list.indexOf(10));
       // To check size of the list
       System.out.println(list.size());

       System.out.println(list);
      
   }
}

