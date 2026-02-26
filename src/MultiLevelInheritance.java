import java.util.Scanner;
class Plate{
    int l, b;
    Plate(int x, int y){
        l = x;
        b = y;
        System.out.println("Plate constructor called");
        System.out.println("Length = " +l);
        System.out.println("Breadth = " +b);
    }
}
class Box extends Plate{
    int h;
    Box(int x, int y, int z){
        super (x, y);
        h = z;
        System.out.println("Box constructor called");
        System.out.println("Height = " +h);
    }
}
class WoodBox extends Box{
    int t;
    WoodBox(int x, int y, int z, int w) {
        super(x, y, z);
        t = w;
        System.out.println("WoodBox constructor called");
        System.out.println("Thickness = " +t);
    }
}
public class MultiLevelInheritance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length:");
        int x = sc.nextInt();

        System.out.println("Enter breadth:");
        int y = sc.nextInt();

        System.out.println("Enter height:");
        int z = sc.nextInt();

        System.out.println("Enter thickness:");
        int w = sc.nextInt();

        new WoodBox(x, y, z, w);
        sc.close();
    }
}
