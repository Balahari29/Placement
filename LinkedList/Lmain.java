public class Lmain {
  public static void main(String[] args) {
      //LinkedListExp li = new LinkedListExp();
      Doubly d = new Doubly();
      d.add(10);
      d.add(20);
      d.add(30);
      d.add(40);
      d.addFirst(5);
      d.addLast(50);
     
      d.adMid(35, 4);
       d.display();
     
      // li.add(10);
      // li.add(20);
      // li.add(30);
      // li.add(40);
      // li.addFirst(5);
      // li.addLast(50);
      // li.removeMid(2);
      // li.addMid(35, 3);
      
      // //li.removefirst();
      // //li.display();
      // li.sum();
      // li.removelast();
      // li.display();
      
  }
}
