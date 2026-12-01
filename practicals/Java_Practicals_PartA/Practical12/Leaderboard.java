import java.util.*;
public class Leaderboard {
    public static void main(String[] args){
        Map<String,Integer> scores=Map.of("Riya",90,"Dev",95,"Asha",95,"Mira",82);
        List<Map.Entry<String,Integer>> list=new ArrayList<>(scores.entrySet());
        list.sort((a,b)->{int c=b.getValue().compareTo(a.getValue());return c!=0?c:a.getKey().compareTo(b.getKey());});
        for(int i=0;i<Math.min(3,list.size());i++)System.out.println(list.get(i).getKey()+" "+list.get(i).getValue());
    }
}
