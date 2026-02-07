public class Shape {

    private double area;
    public Shape(double area) {
        this.area = area;
    }
    public double getArea() {
        return area;
    }
    public void setArea(double area) {
        this.area = area;
    }
    public void calculateArea() {
        System.out.println("Area of the shape is: " + getArea());
    }






}
