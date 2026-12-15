package CircularLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularLinkedList<Integer> clist=new CircularLinkedList<Integer>();
        clist.addFirst(2);
        clist.addFirst(5);
        clist.addFirst(3);
        clist.addLast(6);
        clist.addLast(7);
        clist.addLast(9);      //       5 2 6 7 9
      clist.removeFirst();
        System.out.println(clist.getFirst());//5
        System.out.println(clist.getLast());//9
        clist.display();  //5 2 6 7 9  -->5
        clist.rotate();
        clist.display();// 2 6 7 9 5 -->2
    }
}
