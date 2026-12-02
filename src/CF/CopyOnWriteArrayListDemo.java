package CF;

import java.util.ArrayList;
import java.util.List;

public class CopyOnWriteArrayListDemo {
    public static void main(String[] args){
        CopyOnWriteArrayListDemo list = new CopyOnWriteArrayListDemo();
        //"Copy on write" means that  whenever a write operation
        //like adding or removing element
        //instead of direct modifying that existing list
        //a new copy of the list is created , and the modification is applied to that copy
        //this ensures that others thread reading the list while its being modified are unaffected

        //Read Operations: fast and direct , since they happen on a stable list without interference from modifications.
        //write operations: a new  ipy of the list is created for every modification
        //the reference to the list is then updated so that reads use this new list.

        //
         //Ex
//        List<String> shoppingList = new ArrayList<>();
//        shoppingList.add("Milk");
//        shoppingList.add("Eggs");
//        shoppingList.add("Bread");
//        System.out.println("Initial Shopping List: " + shoppingList);
//        for(String item:shoppingList){
//            System.out.println(item);
//            //try to modify list while reading
//            if(item.equals("Eggs")){
//                shoppingList.add("Butter");
//                System.out.println("Added Butter While Reading");
//            }
//        }
//        System.out.println("Updated Shopping List" + shoppingList);
        List<String> shoppingList = new ArrayList<>();
        shoppingList.add("Milk");
        shoppingList.add("Eggs");
        shoppingList.add("Bread");
        System.out.println("Initial Shopping List" + shoppingList);
        for(String item:shoppingList){
            System.out.println(item);
            if(item.equals("Eggs")){
                shoppingList.add("Butter");
                System.out.println("Add Butter While Reading");
            }
        }
        System.out.println("Updated Shopping List" + shoppingList);
    }
}
