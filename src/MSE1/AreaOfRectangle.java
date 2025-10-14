package MSE1;

public class AreaOfRectangle {
    int length;
    int breadth;
    AreaOfRectangle(int l, int b){
        length = l;
        breadth = b;
    }
    int calculateArea(){
        return length*breadth;
    }
}
