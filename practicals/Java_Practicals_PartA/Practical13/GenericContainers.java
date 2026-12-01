class Box<T> {
    private T value; void set(T v){value=v;} T get(){return value;}
}
class Pair<A,B> {
    A first; B second; Pair(A a,B b){first=a;second=b;}
    public String toString(){return first+", "+second;}
}
public class GenericContainers {
    static <T>T first(T[] values){return values[0];}
    public static void main(String[] args){
        Box<String> box=new Box<>();box.set("Java");
        Pair<String,Integer> pair=new Pair<>("Age",21);
        String[] words={"Hello","World"};
        System.out.println(box.get());System.out.println(pair);System.out.println(first(words));
    }
}
