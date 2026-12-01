import java.util.NoSuchElementException;
class GenericStack<T> {
    private Object[] data;private int top=0;
    GenericStack(int size){data=new Object[size];}
    void push(T value){if(top==data.length)throw new IllegalStateException("Stack full");data[top++]=value;}
    @SuppressWarnings("unchecked") T pop(){if(top==0)throw new NoSuchElementException("Stack empty");return (T)data[--top];}
    boolean isEmpty(){return top==0;}
}
public class GenericStackDemo {
    public static void main(String[] args){
        GenericStack<String> words=new GenericStack<>(5);words.push("Java");words.push("OOP");
        System.out.println(words.pop());
        GenericStack<Integer> nums=new GenericStack<>(5);nums.push(10);System.out.println(nums.pop());
    }
}
