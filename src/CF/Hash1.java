package CF;

import java.security.Key;
//Collision Diffrent Output but input same
public class Hash1 {
    public static void main(String[] args){
        System.out.println(SimpleHash("ABC"));
        System.out.println(SimpleHash("DEF"));
    }
    public static int SimpleHash(String key){
        int sum = 0;
        for(char c : key.toCharArray()){
            sum += (int) c;
        }
        return sum % 10;
    }
}
