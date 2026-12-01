public class BoundedStats {
    static <N extends Number> double average(N[] values){
        double sum=0;for(N n:values)sum+=n.doubleValue();return values.length==0?0:sum/values.length;
    }
    public static void main(String[] args){
        Integer[] a={1,2,3};Double[] b={2.5,3.5};Long[] c={10L,20L};
        System.out.println(average(a));System.out.println(average(b));System.out.println(average(c));
    }
}
