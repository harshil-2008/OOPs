import java.io.*;
class StudentData implements Serializable {
    private static final long serialVersionUID=1L;
    String name; transient String temporaryNote; int age;
    StudentData(String n,int a,String note){name=n;age=a;temporaryNote=note;}
}
public class SaveLoadDemo {
    public static void main(String[] args)throws Exception{
        StudentData[] data={new StudentData("Asha",20,"temporary")};
        try(ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream("students.dat"))){out.writeObject(data);}
        try(ObjectInputStream in=new ObjectInputStream(new FileInputStream("students.dat"))){
            StudentData[] loaded=(StudentData[])in.readObject();
            System.out.println(loaded[0].name+" "+loaded[0].age+" note="+loaded[0].temporaryNote);
        }
    }
}
