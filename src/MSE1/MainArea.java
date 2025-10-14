package MSE1;

import java.util.Scanner;

public class MainArea {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int len = sc.nextInt();
        int bre = sc.nextInt();
        AreaOfRectangle rec=new AreaOfRectangle(len,bre);
        System.out.println(rec.calculateArea());
    }
}
