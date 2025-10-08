import java.util.Arrays;
import java.util.Scanner;
public class trianglePattern {
    public static void main(String [] args) {
       Scanner sc=new Scanner(System.in);

//    int a[]={1,2,3,4,5,6},n=a.length,d=4,b[]=new int[d],i;
//    for(i=0;i<d;i++){
//        b[i]=a[i];
//    }
//    while(i<n){
//        a[i-d]=a[i];
//        i++;
//    }
//    for(int j=n-d;j<n;j++){
//        a[j]=b[j-(n-d)];
//    }
//    System.out.println(Arrays.toString(a));

        int n=5;
 for(int i=0;i<n*2-1;i++){
     for(int j=0;j<n;j++){
         if((i>=j && j%2==0 && i%2==0 && i+j<=n*2-2) ||(i>=j && j%2==1 && i%2==1 && i+j<=n*2-2))
             System.out.print("* ");
         else System.out.print("  ");
     }
     System.out.println();
 }
}
    }

