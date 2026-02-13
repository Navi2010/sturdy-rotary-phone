public class shapeRunner {
    public static void main(String[] args){
        Shape[] shape = new Shape[2];
        shape[0] = new Square(5);
        shape[1] = new Triangle(2, 2);
        System.out.println("Area of the square: " + shape[0].getArea());
        System.out.println("Area of the triangle: "+ shape[1].getArea());

    }
}
