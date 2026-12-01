import java.util.*;
class OutOfStockException extends Exception {
    int shortfall;
    OutOfStockException(int n){super("Out of stock. Shortfall: "+n);shortfall=n;}
}
class InvalidQuantityException extends Exception {
    InvalidQuantityException(){super("Quantity must be positive");}
}
class Warehouse {
    int stock=8;
    void issue(String item,int qty)throws OutOfStockException,InvalidQuantityException{
        if(qty<=0)throw new InvalidQuantityException();
        if(qty>stock)throw new OutOfStockException(qty-stock);
        stock-=qty;System.out.println("Issued "+qty+" "+item);
    }
}
public class StockIssue {
    public static void main(String[] args) {
        Warehouse w=new Warehouse(); int[] requests={3,7,0,2};
        for(int q:requests)try{w.issue("pens",q);}
        catch(OutOfStockException|InvalidQuantityException e){System.out.println(e.getMessage());}
        System.out.println("Stock left: "+w.stock);
    }
}
