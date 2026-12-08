package CF;

import java.lang.ref.WeakReference;

public class GC {
    public static void main(String[] args){
        //Strong Reference
        /*Phone phone = new Phone("Apple","16 Pro Max");
        System.out.println(phone);
        phone = null;
        //
        System.out.println(phone);*/

        //Weak Reference

        WeakReference<Phone> phoneWeakReference = new WeakReference<>(new Phone("Apple","16 Pro Max"));
        System.out.println(phoneWeakReference.get());
        System.gc();
        try{
            Thread.sleep(10000);
        }catch (Exception ignored){

        }
        System.out.println(phoneWeakReference.get());
    }
}
class Phone{
    String Brand;
    String Model;

    public Phone(String brand, String model) {
        this.Brand = brand;
        this.Model = model;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "Brand='" + Brand + '\'' +
                ", Model='" + Model + '\'' +
                '}';
    }
}
