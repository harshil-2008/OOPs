import java.util.*;
class Item { String name; Item(String n){name=n;} }
class ItemService {
    private List<Item> items=new ArrayList<>();
    void add(String name){if(name==null||name.isBlank())throw new IllegalArgumentException("Name required");items.add(new Item(name));}
    int count(){return items.size();}
}
public class TinyLayeredApp {
    public static void main(String[] args){
        ItemService service=new ItemService();service.add("Notebook");service.add("Pen");
        System.out.println("Items: "+service.count());
    }
}
