//  write a program  to convert a string to lowercsae
public class program18 {
    public static void main(String[] args) {
        String name ="PIYUSH";
        name = name.toLowerCase();
        System.out.println(name);
        //    problem2
      
        String text ="This is piyush";
       
    
        text = text.replace("","_");

        System.out.println(text);
        // problem3
        String letter = "Dear <|name|>, Thanks a lot!";

        letter = letter.replace("<|name|>", "piyush" );
       
      System.out.println(letter);
    //   problem 4


    
    }
}
 