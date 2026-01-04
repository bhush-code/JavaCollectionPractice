import com.sun.source.tree.ArrayAccessTree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

// ArrayList<>() is concrete implementation of List interface.

// Dynamic resizable array
// Maintains insertion order
// allow duplicates
// Allow Multiple null values
// Support random acces via index
// Not Synchronized (Not Thread-safe)
// use plain object array Internally

// used for clone() method
class Box
{
    int value;
    Box(int value)
    {
         this.value=value;
    }
}

public class ArrayListExample {
    public static void main(String[] args) {

        List<Integer> list=new ArrayList<>(); // by default initial capacity is 10  of internal array
        List<Integer> list2=new ArrayList<>(12); // Custom user defined capacity of the internal array

        //methods:
        //add(e) -> at given element at end of the list
        //add(i,e)->add element at given index,shifts elements accordingly
        list.add(1);
        list.add(2);
        System.out.println(list); // o/p: [1,2]
        list.add(1,3);
        System.out.println(list); // o/p: [1,3,2]

        //get(i) -> get element by index starting from 0
        int ele=list.get(0);
        System.out.println(ele); // o/p: 1

        //set(i,e) -> update the element at given index
        list.set(0,5);
        System.out.println(list); //o/p : [5,3,2]
        //list.set(3,6);// throws index out of bound exception as list is 3 starting from 0 and we are trying to update at index 3.
        //System.out.println(list); //o/p : IndexOutOfBoundsException.


        //remove(index)- remove by index and return removed element
        int removed=list.remove(1);
        System.out.println(removed); //o/p: 3
        System.out.println(list); // o/p: [5,2] left shift remaining elements

        //Fail Fast Behavior (iterator Pitfall)
        List<String> list1=new ArrayList<>();
        list1.add("Bhushan");
        list1.add("Bharat");
//
//        for(String s:list1)
//        {
//            System.out.print(s+" ");
//            list1.remove(s); //ConcurrentModificationException
//        }
//        System.out.println(list1);

        // use iterator.remove() for safe remove to avoid ConcurrentModificationException

        Iterator<String> it=list1.iterator();

        while (it.hasNext())
        {
            String s=it.next();
            if(s.equals("Bhushan"))
            {
                it.remove(); //safe
            }

        }

        System.out.println(list1); //o/p: ["Bharat"]

        // ensureCapacity(int i) -> Gurantee minimun capacity later
        //                          On demand during runtim
        //                          Can be called multiple times
        ArrayList<Integer> list3=new ArrayList<>();
        list3.add(1);
        list3.add(2);
        list3.add(4);
        if(list3.size()>=3)
        {
            list3.ensureCapacity(1000);
        }
        System.out.println(list3);

        // trimToSize() -> Reduces internal array capacity to the current size() of the list

        ArrayList<Integer> list4=new ArrayList<>(100); // initialCapacity

        list4.add(1);
        list4.add(2);

        System.out.println(list4.size());// o/p: 2
        list4.trimToSize(); // capacity shrinks from 100 to 2 // to free unused allocated memory

        //addAll(Collection c) -> This method is used to append all the elements from specific collection to end of the mentioned list.

        ArrayList<String> l1=new ArrayList<>();
        l1.add("Java");
        l1.add("Python");

        ArrayList<String> l2=new ArrayList<>();
        l2.add("JavaScript");
        l2.add("SQL");

        // adding all elements from l2 to l1
        l1.addAll(l2);
        System.out.println(l1);

        //clear() -> this method remove all the elements from any list.
        l1.clear();
        System.out.println(l1); //o/p: []

        //indexOf(Object o) -> It returns the index of the specified element or -1 in case element is not in the list.
        int idx=l2.indexOf("SQL");
        System.out.println(idx); // o/p: 1

        // isEmpty() -> Returns true if list contains no elements

        List<Integer> l3=new ArrayList<>();

        System.out.println(l3.isEmpty()); // o/p: true

        //lastIndexOf(Object o) -> returns index of the last occurrence of a specific element or -1 in case the element is not in the list.
        List<String> strList=new ArrayList<>();

        strList.add("Java");
        strList.add("Python");
        strList.add("Java");

        System.out.println(strList.lastIndexOf("Java")); // o/p: 2


        //clone() -> Creates shallow copy

        ArrayList<Box> box_list=new ArrayList<>();
        box_list.add(new Box(10));
        box_list.add(new Box(11));
        ArrayList<Box> copy_list=(ArrayList<Box>) box_list.clone();
        copy_list.get(0).value=25;
        System.out.println(copy_list.get(0).value); // o/p: 25
        System.out.println(box_list.get(0).value); // o/p: shallow copy updates original list as Box is mutable.


        //contains(Object o)  -> returns true if the element is present in the list else returns false
        Box newBox=new Box(26);
        box_list.add(newBox);
        System.out.println(box_list.contains(newBox)); //o/p: true


        // Arrays,asList() -> Fixed size but mutable element
        // Cannot add/remove elements - throws UnsupportedOperationException
        // Allow null
        // Backed by the original array -> Changes reflect both ways
        String [] arr={"A","B"};
        List<String> arr_list=Arrays.asList(arr);

        arr_list.set(0,"C");
        System.out.println(arr_list); // o/p: ["C","B"]
        for(String s: arr)
        {
            System.out.print(s+" "); // o/p: C B
        }
        System.out.println();

        //List.of() -> create immutable list and doesn't allow null
        List<String> fixed_list= List.of("A","B");
//        fixed_list.set(0,"K"); // UnsupportedOperationException
//        fixed_list.add("G"); // UnsupportedOperationException
          System.out.println(fixed_list);





























    }
}
