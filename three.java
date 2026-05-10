class Shape{
    String color;

    void area(){
        System.out.println("Displays Area");
    }
}

class Triangle extends Shape{

    void area(int l, int h){
        System.out.println((1.0/2) * l * h);
    }
}

class Circle extends Shape{

    void area(int r){
        System.out.println(3.14 * r * r);
    }
}

public class three{

    public static void main(String[] args) {

        Triangle t1 = new Triangle();
        t1.color = "Red";

        System.out.println(t1.color);
        t1.area(10, 20);

        Circle c1 = new Circle();
        c1.area(7);
    }
}