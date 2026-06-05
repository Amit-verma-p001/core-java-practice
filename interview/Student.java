package interview;

public class Student implements Cloneable {

    int id = 134;
    public Object clone() throws CloneNotSupportedException{
        return super.clone();
    }
}
    
