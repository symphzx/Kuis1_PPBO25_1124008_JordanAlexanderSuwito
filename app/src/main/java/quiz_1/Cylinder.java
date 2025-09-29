package quiz_1;

public class Cylinder extends Object3D {
    int radius;
    int height;

    public Cylinder(int radius, int height){
        super(ShapeName.CYLINDER);
        this.radius = radius;
        this.height = height;
    }

    @Override
    public double getVolume() {
        return (3.14 * Math.pow(3, radius) * height);
    }

    @Override
    public double getSurfaceArea() {
        return (2 * 3.14 * Math.pow(2, radius) + 2 * 3.14 * radius * height);
    }
}
