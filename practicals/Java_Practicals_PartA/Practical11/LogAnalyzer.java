import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.io.*;
public class LogAnalyzer {
    public static void main(String[] args)throws Exception{
        Path dir=Paths.get("logs");Files.createDirectories(dir);
        Files.writeString(dir.resolve("one.txt"),"INFO started\\nERROR failed\\n");
        Files.writeString(dir.resolve("two.txt"),"INFO ready\\nERROR timeout\\n");
        int lines=0,hits=0;String keyword="ERROR";
        try(DirectoryStream<Path> files=Files.newDirectoryStream(dir,"*.txt")){
            for(Path p:files){
                int local=0;
                try(BufferedReader br=Files.newBufferedReader(p)){
                    String s;while((s=br.readLine())!=null){lines++;local++;if(s.contains(keyword))hits++;}
                }
                BasicFileAttributes a=Files.readAttributes(p,BasicFileAttributes.class);
                System.out.println(p.getFileName()+" lines="+local+" bytes="+a.size());
            }
        }
        System.out.println("Total lines: "+lines+", keyword matches: "+hits);
    }
}
