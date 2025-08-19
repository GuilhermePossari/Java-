public class Rectangle {
    private double length = 1;
    private double width = 1;

    public void setLength(double length) {
        if(isPositive(length)) {
            this.length = length;
        }
        else {
            System.out.println("Valor invalido");
        }
    }

    public void setWidth(double width) {
        if(isPositive(width)) {
            this.width = width;
        }
        else {
            System.out.println("Valor invalido");
        }
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public double setPerimetro (double length, double width) {
        return (length + width);
    }

    public double setArea (double length, double width) {
        return (length * width);
    }

    public boolean isPositive(double valor){
        return valor > 0;
    }
}
