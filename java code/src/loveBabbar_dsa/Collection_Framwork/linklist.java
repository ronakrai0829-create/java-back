package loveBabbar_dsa.Collection_Framwork;

import java.util.*;

public class linklist {
    static void main() {






        LinkedList<Integer> list = new LinkedList<>();
        list.add(10);
                list.add(20);
                list.add(30);
                list.add(40);
                System.out.println(list);
                list.remove(0);
                System.out.println(list);

                LinkedList<Integer> list2 = new LinkedList<>();
                list2.add(100);
                list2.add(300);
                list2.add(20);

                list.addAll(list2);
                System.out.println(list);

                list.removeAll(list2);
                System.out.println(list);

                System.out.println(list.size());

                Iterator<Integer> iterator = list.iterator();
                while(iterator.hasNext()){
                    System.out.println("Element: " +iterator.next());
                }

                //get and set
                LinkedList<Integer> list3 = new LinkedList<>();
                list3.add(44);
                list3.add(24);
                list3.add(55);

                System.out.println(list3.get(2));
                System.out.println("Before set: " + list3);
                list3.set(0,100);
                System.out.println("After set: " + list3);


                //convert any arraylist in array

                Object[] arr = list3.toArray();
                for (Object obj: arr){
                    System.out.println(obj);
                }

                /* contain: to check weather element is present in array or not
                 * and give output as true or false */
                System.out.println  (list3.contains(100));
                System.out.println  (list3.contains(69));

                LinkedList<Integer> list4 = new LinkedList<>();
                list4.add(22);
                list4.add(12);
                list4.add(3);
                list4.add(1);
                System.out.println("print list4 elements:" + list4);

                //sort an arraylist in ascending order
                list4.sort(null);
                System.out.println("print list4 elements:" + list4);

                //sort an arraylist in descending order
                list4.sort(Comparator.reverseOrder());
                System.out.println("print list4 elements:" + list4);

//                //clone
//                ArrayList<Integer> newList  = (ArrayList<Integer>) list.clone();
//                System.out.println(newList);

                //set capacity of array
                LinkedList<Integer> marks = new LinkedList<>();
                marks.isEmpty();

                //to check array is empty or not
                System.out.println(marks.isEmpty());

                //finding index of element
               // System.out.println(newList.indexOf(30));

                System.out.println(list3);
                System.out.println(list3.indexOf(24));
                list.add(50);
                list.add(22);
                list.add(50);
                list.add(33);
                list.add(67);
                System.out.println(list);
                System.out.println(list.lastIndexOf(50));

                //addFirst and addLast
                list.remove(3);
                list.remove(3);
                list.remove(3);
                System.out.println("Printing original list: "+list);
                list.addFirst(10);
                System.out.println("add ele in first index"+list);
                list.addLast(90);
                System.out.println("add ele in last index"+list);
                list.removeFirst();
                System.out.println("first ele remove"+list);
                list.removeLast();
                System.out.println("last ele remove"+list);
            }
        }
