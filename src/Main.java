import java.util.HashMap;

public class Main {
    public static void main(String[] args){

        // HashMap = A data structure that stores key-value pairs
        //           Keys are unique, but values can be duplicated
        //           Does not maintain any order, but is memory efficient
        //           HashMap<Key, Value>

        HashMap<String, Double> map = new HashMap<>();

        map.put("Mouse", 7000.00);
        map.put("Chicken", 300.00);
        map.put("Phone", 20000.00);

        //map.remove("Mouse");

        System.out.println(map.get("Mouse")); // getting the value

        System.out.println(map.containsKey("Mouse")); // is there a key of "Mouse"
        System.out.println(map.containsKey("Chicken"));

        if(map.containsKey("Phone")){
            System.out.println(map.get("Phone"));
        }
        else {
            System.out.println("Key not found");
        }

        System.out.println(map.containsValue(300.00)); // Value
        System.out.println(map.size());

        for(String key : map.keySet()){
            System.out.println(key + " : $" + map.get(key));
        }
    }
}
