package fileinjava;
import java.io.*;
public class JavainFile {
   public static void main(String[] args) throws IOException {
     File file = new File("fileinjava/amit2.txt");
   if (  file.createNewFile()) {
    System.out.println("file is create");
   }
   else{
    System.out.println("already exest");
   }
FileWriter writer = new FileWriter(file ,true);
writer.write("hello world this is file can be write do any things we doing some crzy");
writer.close();


System.out.println("Writeing is done");
System.out.println("now ! reading file");
FileReader filerReader = new FileReader(file);
filerReader.read();
int  data;
while ((data= filerReader.read())!=-1) {
    System.out.print((char)data);
}
// if (file.delete()) {
//     System.out.println("Delete");
// }else{
//     System.out.println("not found or not delete");
// }
System.out.println();
System.out.println(file.length());
System.out.println(file.canExecute());
System.out.println(file.canRead());
System.out.println(file.exists());
System.out.println(file.canWrite());
filerReader.close();
   }
    
}
