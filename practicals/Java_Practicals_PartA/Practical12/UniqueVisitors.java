import java.util.*;
public class UniqueVisitors {
    public static void main(String[] args){
        String[] names={"riya","dev","riya","asha","dev","mira"};
        Set<String> all=new HashSet<>(Arrays.asList(names));
        Set<String> ordered=new LinkedHashSet<>(Arrays.asList(names));
        System.out.println("Unique count: "+all.size());
        int n=0;for(String name:ordered){if(n++==3)break;System.out.println(name);}
    }
}
