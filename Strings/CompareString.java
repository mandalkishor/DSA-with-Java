public class CompareString {
    public static void main(String[] args) {
        String s1="Tony";
        String s2="Tony";
        String s3=new String("Tony");

        if(s1==s2){
            System.out.println("string are equal");
        }
        else{
            System.out.println("strings are not equal");
        }
        
        //is method se compare nhi hota hai new keyword wale strings
        if(s1==s3){
            System.out.println("strings are equal");
        }
        else{
            System.out.println("string are not equal");
        }

        
        //agar new keyword se string ko define karte hai to is method se compare  karte hai
        if(s1.equals(s3)){
            System.out.println("strings are equal");
        }
        else{
            System.out.println("strings are not equal");
        }
    }
}
