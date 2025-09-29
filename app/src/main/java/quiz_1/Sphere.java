package quiz_1;

public class Sphere extends Object3D {
    int radius;

    public Sphere(int radius){
        super(ShapeName.SHPERE);
        this.radius = radius;
    }

    @Override
    public double getVolume() {
        return (4/3 * 3.14 * Math.pow(3, radius));
    }

    @Override
    public double getSurfaceArea() {
        return (4 * 3.14 * Math.pow(2, radius));
    }
}
