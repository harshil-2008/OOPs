import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.io.*;
public class FolderReport {
    public static void main(String[] args)throws Exception{
        Path root=Paths.get(".");StringBuilder report=new StringBuilder();
        try(var paths=Files.walk(root)){
            paths.filter(Files::isRegularFile).forEach(p->{
                try{
                    BasicFileAttributes a=Files.readAttributes(p,BasicFileAttributes.class);
                    report.append(p).append(" | ").append(a.size()).append(" bytes | ")
                          .append(a.lastModifiedTime()).append("\\n");
                }catch(IOException e){System.out.println(e.getMessage());}
            });
        }
        Files.writeString(Paths.get("folder-report.txt"),report.toString());
        System.out.println("Report written to folder-report.txt");
    }
}
