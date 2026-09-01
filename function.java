public class function {
     // Area of a Rectangle

    public static int Area(int l, int w) {
        return l * w;
    }

    // Area of a Triangle

    public static double Area(float b, double h) {
        return 0.5 * b * h;
    }
    
    // Area of a Circle

    public static  int Area(int r) {
        return (int)(3.14 * r * r);
    }

    public static void main(String[] args) {

        System.out.println("Circle Area: " + Area(5));
        System.out.println("Rectangle Area: " + Area(4, 6));
        System.out.println("Triangle Area: " + Area(3.0f, 8.0));
    }

    }
    

