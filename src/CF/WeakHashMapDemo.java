package CF;


import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
/*
public class WeakHashMapDemo {
    public static void main(String[] args) {
        WeakHashMap<String,Image> imageCache = new WeakHashMap<>();
        loadCache(imageCache);
        //imageCache.put(new String("img1"), new Image("Image 1"));
        //imageCache.put(new String("img2"), new Image("Image 2"));//String Literal it store in string pool it cant
        //remove until the code finished , so we have to create non literals keys for collecting garbage

        System.out.println(imageCache);
        System.gc();
        simulateApplicationRunning();
        System.out.println("Cache After Running (Some Entries May Be Cleared: " + imageCache);
    }
    private static void simulateApplicationRunning() {
        try {
            System.out.println("Simulation Application Running");
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    //Strong Reference
    public static void loadCache (Map<String,Image> imageCache){
        String k1 = new String("img1");
        String k2 = new String("img2");
        imageCache.put(k1, new Image("Image 1"));
        imageCache.put(k2, new Image("Image 2"));
    }
}
class Image{
    private String name;

    public Image(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Image{" +
                "name='" + name + '\'' +
                '}';
    }
}*/
public class WeakHashMapDemo {
    public static void main(String[] args) {
        WeakHashMap<String, Image> imageCache = new WeakHashMap<>();
        LoadCache(imageCache);
        System.out.println(imageCache);
        System.gc();
        SimulateApplicationRunning();
        System.out.println("Cache After Running (Some Entries May Be Cleared: " + imageCache);

    }
    private static void SimulateApplicationRunning(){
        try{
            System.out.println("SimulateApplicationRunning");
            Thread.sleep(10000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
        public static void LoadCache (Map<String, Image> imageCache){
        String K1 = new String("img1");
        String K2 = new String("img2");
        imageCache.put(K1,new Image("Image1"));
        imageCache.put(K2,new Image("Image2"));
            System.out.println(imageCache);
        }
    }

class Image{
    private String name;
    Image(String name){
        this.name = name;
    }

    @Override
    public String toString() {
        return "Image{" +
                "name='" + name + '\'' +
                '}';
    }
}