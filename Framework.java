import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Stack;
import java.util.Queue;
import java.util.PriorityQueue;

    public static void main(String[] args){
     // Array list
     ArrayList<String> studentsName=new ArrayList<String>();
     studentsName.add("Aman");
     List<Integer> list= new ArrayList<>();
     
     list.add(1);
     list.add(2);
     list.add(3);
     list.add(4);
     list.add(2,30);
     System.err.println(list);
     // we can also add two list in one list by newlist.add(list)
     // for fetching
     // list.get("index")
     // list .remove(index)
     // list.clear() empty the list
     // time complexity O(n) 
     // set function 
     // list .set(2,1000) chamge the value of particular index
     // contains list.contains(values) check if  contain the value or not
    // iteration 
    // for (i : list){
    //  write the code   
    // }




    // Iterator 

    Iterator<Integer> it = list.iterator();

    while (it.hasNext()){
      System.out.println("iterator" + it.next());
    }





    // Stacks

    Stack<String> animals= new Stack<>();

    animals.push("Lion");
    animals.push("Tiger");
    animals.push("Hyena");
    animals.push("Cat");

    System.out.println(animals.peek());
    System.out.println(animals.pop());
    System.out.println(animals.pop());
    System.out.println(animals);
    


    // queue

    Queue<Integer> queue=new LinkedList<>();

    queue.offer(12);
    queue.offer(24);
    queue.offer(36);
    queue.offer(48);
    System.out.println(queue);
    System.err.println(queue.poll());
    System.out.println(queue.peek());
  
    

    // Priority queue

    PriorityQueue<Integer> pq =new PriorityQueue<>();
    pq.offer(1);
    pq.offer(3);
    pq.offer(2);
    pq.offer(4);
    System.out.println(pq);
    










    
    }
  