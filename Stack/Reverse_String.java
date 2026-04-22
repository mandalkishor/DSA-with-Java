import java.util.*;
public class Reverse_String {
    public static void Reverse(Stack<Character>s, String K){
       for(int i=0; i<K.length(); i++){
        s.push(K.charAt(i));
       }
       while(!s.isEmpty()){
        System.out.print(s.pop()+" ");
    }
    }
    public static void main(String[] args) {
        Stack<Character>s=new Stack<>();
        String K="Kishor";

        Reverse(s,K);
       

    }
}
