public class program20 {
    public static void main(String[] args) {
        float[]marks ={40.3f,45.8f,78.3f,56.5f,76.5f};
        float sum =0;
        

        for(int i=0;i<marks.length;i++){
            sum = sum+marks[i];
        }
        System.out.println("The value of sum is:"+sum);
    }
}
