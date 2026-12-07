package CF;

import java.security.Key;
//Collision Diffrent Output but input same
//public class Hash1 {
//    public static void main(String[] args){
//        System.out.println(SimpleHash("ABC"));
//        System.out.println(SimpleHash("DEF"));
//    }
//    public static int SimpleHash(String key){
//        int sum = 0;
//        for(char c : key.toCharArray()){
//            sum += (int) c;
//        }
//        return sum % 10;
//    }
//}
public class Hash1 {
    public static void main(String[] args){
        System.out.println(SimpleHash("ABC"));//65,66,67 = 198%10 = 8
        System.out.println(SimpleHash("DEF"));//68,69,70 = 207%10 = 7
    }
    public static int SimpleHash(String key){
        int sum = 0;
        for(char c : key.toCharArray()){
            sum += (int) c;
        }
        return sum % 10;
    }
}//these numbers 65,66,67,68,69,70 come from something called ASCII table()American Standard Code For information interchange
// Computers represent characters using numbers. Each character has a numerical values