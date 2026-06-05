package basics;
import java.util.ArrayList;
public class arraylist {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(0);
        list.add(1);
        list.add(3);
        list.add(4);
        list.add(5);
System.out.println(list);
// add in between 
list.add(2, 2);
System.out.println(list);
// update
list.set(0,100);
System.out.println(list);
// delete
list.remove(4);
System.out.println(list);
// find the size
int size =list.size();
System.out.println("List of size is : "+size);
//loop on  ways

System.out.println();
// 1st ways
for(int i : list){
    System.out.print(i+",");
}
    }
}
