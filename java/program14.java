
class overloading{

    void add(int a, int b){
      System.out.println("sum="+(a+b));
    }
     void add(double a,double b){
      System.out.println("sum="+(a+b));


}

public static void main(String[] args) {
      overloading Ob = new overloading();

      Ob.add(10,20);
      Ob.add(10.4,20.5);


}
   
}
 