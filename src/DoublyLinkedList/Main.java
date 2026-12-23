package DoublyLinkedList;

public class Main {
    public static void main(String[] args) {
        DoublyLinkedList<Integer> dlist=new DoublyLinkedList<Integer>();
        dlist.addFirst(1);    //    1 4 5 7
        dlist.addFirst(2);
        dlist.addLast(4);
        dlist.addLast(5);
        dlist.addLast(7);
        dlist.addLast(8);
        dlist.removeFirst();
        dlist.removeLast();
        System.out.println(dlist.getFirst());//1
        System.out.println(dlist.getLast());//7
        dlist.display();  //null<-- header<--> 1 <-->4 <-->5<-->7<--> trailer-->null


    }
}
