import java.util.*;

public class MergeAscDescArraysWithoutDupilicate {
    public static void main(String[] args) {
        int a[] = {3, 6, 9, 9}, b[] = {10, 9, 9, 9, 5}, n = a.length , m = b.length ;
       Set<Integer> c = new TreeSet<Integer>();
//        for (int num : b) {
//            c.add(num);
//        }
//        for (int num : a) {
//            c.add(num);
//        }
        if(b[0]>b[1]) Sort(b);
       else Sort(a);
       int i=0,j=0,p=0;
       while(i<n && j<m){
           if(a[i]<=b[j]){
               c.add(a[i]);
               i++;
           }
           else{
               c.add(b[j]);
               j++;
           }
       }
        while(j<m){
            c.add(b[j]);
            j++;
        }
        while(i<n){
            c.add(a[i]);
            i++;
        }
        System.out.println(c);
    }

    private static void Sort(int[] b) {
        for(int i=0;i<b.length;i++){
            for(int j=i+1;j<b.length;j++){
                if(b[i]>b[j]){
                    int t=b[i];
                    b[i]=b[j];
                    b[j]=t;
                }
            }
        }
    }
}
