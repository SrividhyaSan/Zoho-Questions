import javax.swing.plaf.synth.SynthSpinnerUI;

public class RemoveDupFirstOccurInChr_SecOccurInNum {
    public static void main(String[]args){
        StringBuilder a=new StringBuilder("a1b2c34c3b2cb3a1d");
        for(int i=1;i<a.length();i++){
            char ch1=a.charAt(i);
            for(int j=i-1;j>=0;j--){
                char ch2=a.charAt(j);
                if(ch2==ch1){
                    if(ch1-'0'>=0 && ch1-'0'<=9){
                        a.deleteCharAt(j);
                        j--;
                    }
                    else{
                        a.deleteCharAt(i);
                    }
                    i--;
                }
            }
        }
        System.out.println(a);
    }
}
