package model;
import java.io.Serializable;
public class Customer implements Serializable {
    private static final long serialVersionUID=1L;
    private final String customerId; private String name,email,mobile;
    public Customer(String id,String name,String email,String mobile){this.customerId=id;this.name=name;this.email=email;this.mobile=mobile;}
    public String getCustomerId(){return customerId;} public String getName(){return name;}
    public String getEmail(){return email;} public String getMobile(){return mobile;}
}
