import model.Circle;
import model.Rectangle;
import model.Shape;

public class Main {
    static void main(String[] args) {
        Shape s1 = new Rectangle(2, 3);
        Shape s2 = new Circle(1);

        System.out.println("--- THÔNG TIN DIỆN TÍCH ---");
        System.out.println("Diện tích hình chữ nhật (2x3): " + s1.area());

        System.out.printf("Diện tích hình tròn (r=1): %.2f\n", s2.area());
    }
}
