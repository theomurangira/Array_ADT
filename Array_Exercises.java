package Array_ADT;
import java.util.random.RandomGenerator;
public class Array_Exercises {
    public static  int[] generate(int start, int end,int sz){
        RandomGenerator generator=RandomGenerator.getDefault();
        int[] numbers=new int[sz];
        for (int i=0;i<sz;++i)
            numbers[i]=generator.nextInt(start,end);

       return numbers;
}
public static double calculate_mean( int[] numbers){
 //TODO}
public static double calculate_std(int[] numbers){
    //TODO
}
public static int calculate_median(int[] numbers){
    //
    public static void main(String[] args) {
        int[] numbers=generate(1,20,101 );

      System.out.println("mean= "+calculate_mean(numbers));
      System.out.println("stdev =  "+calculate_std(numbers)); 
      System.out.println("meadian= "+calculate_median(numbers)); 
    }
    
}
