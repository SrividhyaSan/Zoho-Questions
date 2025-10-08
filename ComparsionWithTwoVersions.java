public class ComparsionWithTwoVersions {
    public static void main(String[] args){
        String version1="0.0.1", version2="00.0001.0.0";
        int i=0,j=0,n=version1.length(),m=version2.length();
        while(i<n || j<m){
            StringBuilder sb=new StringBuilder();
            StringBuilder sb2=new StringBuilder();
            while(i<n && version1.charAt(i)!='.'){
                sb.append(version1.charAt(i));
                i++;
            }
            while(j<m && version2.charAt(j)!='.'){
                sb2.append(version2.charAt(j));
                j++;
            }
            int v1= i>n ?0 : Integer.parseInt(sb.toString()), v2= j>m ? 0: Integer.parseInt(sb2.toString());
            System.out.println("v1 "+v1+" v2 "+v2);
            if(v1>v2){
                System.out.println("1");
                break;
            }
            else if(v2>v1){
                System.out.println("-1");
                break;
            }
            i++; j++;
//            sb.setLength(0); sb2.setLength(0);
        }
        if(i>=n && j>=m) System.out.println("0");
    }
}
