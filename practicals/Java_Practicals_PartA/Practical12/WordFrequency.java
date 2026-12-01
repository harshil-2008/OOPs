import java.util.*;
public class WordFrequency {
    public static void main(String[] args){
        String text="java is fun and java is powerful and useful";
        Map<String,Integer> map=new HashMap<>();
        for(String w:text.toLowerCase().split("\\W+"))map.put(w,map.getOrDefault(w,0)+1);
        List<Map.Entry<String,Integer>> list=new ArrayList<>(map.entrySet());
        list.sort((a,b)->b.getValue().compareTo(a.getValue()));
        for(var e:list)System.out.println(e.getKey()+": "+e.getValue());
    }
}
