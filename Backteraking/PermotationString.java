public class PermotationString {
    public static void findPermotation(String str, String ans){
        //Base Case
        if(str.length()==0){
            System.out.print(ans+" ");
            return;
        }
        //Recursion
        for(int i=0; i<str.length(); i++){
            char curr=str.charAt(i);
            //abecd=ab+de=abde remove c
            String NewString=str.substring(0, i)+str.substring(i+1);
            findPermotation(NewString, ans+curr);
        }
    }
    public static void main(String[] args) {
        String str="abc";
        findPermotation(str, " ");
    }
}
