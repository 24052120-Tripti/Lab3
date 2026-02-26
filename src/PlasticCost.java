import java.util.Scanner;
class sheet2D {
    double l, b;
    double cost2D(){
        return l*b*40;
    }
}
class box3D extends sheet2D{
    double h;
    double cost3D(){
        return l*b*h*60;
    }
}
class PlasticCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        box3D b = new box3D();
        System.out.println("Enter length : ");
        b.l = sc.nextDouble();
        System.out.println("Enter breadth : ");
        b.b = sc.nextDouble();
        System.out.println("Enter height : ");
        b.h = sc.nextDouble();

        System.out.println("Cost of 2D sheet = Rs " + b.cost2D());
        System.out.println("Cost of 3D box = Rs " + b.cost3D());
        sc.close();
    }
}
