package module3;

class rect{
    int length,breadth;
    rect(int l,int b){
        length=l; breadth=b;
    }
    void display(){
        System.out.println("Area: "+length*breadth);
    }
}
public class question5 {
    public static void main(String[] args) {
        rect s1=new rect(15,10);
        s1.display();
    }
}
