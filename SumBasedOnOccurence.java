import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;

public class SumBasedOnOccurence {
    public static void main(String[] args){
        Map<Integer,Integer>map=new HashMap<>();
        Map<Integer,Integer>CntSum=new HashMap<>();
        int a[]={1,2,2,3,3,3,4},cnt[]=new int [a.length],v[]=new int[a.length],c=1,p=0;
        for(int i=0;i<a.length;i++){
            if( i+1<a.length && a[i]==a[i+1]){
                c++;
            }
            else{
                cnt[p]=c;
                c=1;
                v[p++]=a[i];
            }
        }
        System.out.println(Arrays.toString(cnt)+" "+Arrays.toString(v));
        boolean seen[]=new boolean[cnt.length];
        for(int m=0;m<cnt.length;m++){
            if(cnt[m]==0) break;
            if(!seen[cnt[m]]) {
                seen[m] = true;
                int sum = cnt[m] * v[m];
                for (int j = m + 1; j < cnt.length; j++) {
                    if (cnt[j] == 0) break;
                    if (cnt[m] == cnt[j])
                        sum += cnt[j] * v[j];
                }
                System.out.println("count " + cnt[m] + " sum " + sum);
            }        }
//        for(int i=0;i<a.length;i++){
//            map.put(a[i],map.getOrDefault(a[i],0)+1);
//        }
//        for( Integer key: map.keySet()){
//          int cnt=map.get(key);
//          int sum=cnt*key;
//          CntSum.put(cnt,CntSum.getOrDefault(cnt,0)+sum);
//      }
//        System.out.println(CntSum);
    }
}
