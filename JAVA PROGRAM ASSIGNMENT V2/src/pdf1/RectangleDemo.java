package pdf1;

class Rectangle {
    int length = 1;
    int width = 1;

    void setLength(int l) {
        length = l;
    }

    void setWidth(int w) {
        width = w;
    }

    int getLength() {
        return length;
    }

    int getWidth() {
        return width;
    }

    int calculateArea() {
        return length * width;
    }
}

public class RectangleDemo {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle();

        r1.setLength(5);
        r1.setWidth(3);

        r2.setLength(4);
        r2.setWidth(2);

        System.out.println("Rectangle 1 - L:" + r1.getLength() +
                " W:" + r1.getWidth() +
                " Area:" + r1.calculateArea());

        System.out.println("Rectangle 2 - L:" + r2.getLength() +
                " W:" + r2.getWidth() +
                " Area:" + r2.calculateArea());
    }
}
