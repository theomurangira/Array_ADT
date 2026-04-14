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
public static void display(int[]numbers){
    for(int i: numbers){
    if(i%10==0)
        System.out.println();
    System.out.print(i+"\t");
}
}
public static int range(int[] numbers){
    int max=0;
    int min =0;
    for(int i=1;i<numbers.length;++i){
        if (numbers[i]>max)
            max=numbers[i];
        if (numbers[i]<min)
            min=numbers[i];
    }
    return max-min;
}
public static double mean( int[] numbers){
  double sum=0.0;
  for(int i:numbers)
     sum +=i;
  return sum/numbers.length;
  
 }
public static double std(int[] numbers){
    double m=mean(numbers);
    double var=0.0;
    for(int i:numbers)
        var +=Math.pow(i-m,2);
    return Math.sqrt(var/(numbers.length-1));    
}
public static int median(int[] numbers){
    //TODO
    return 0;
}
public static int mode(int[]numbers)
{
    return 0;

}
    public static void main(String[] args) {
        int[] numbers=generate(1,20,100 );
      System.out.println("range : "+range(numbers));
      System.out.println("mean : "+mean(numbers));
      System.out.println("stdev :  "+std(numbers)); 
      System.out.println("meadian : "+median(numbers)); 
      System.out.println("mode : " +mode(numbers));
    }
    
}
