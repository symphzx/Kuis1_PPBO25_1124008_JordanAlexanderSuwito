package quiz_1;

public class Cuboid extends Object3D{
    int width;
    int height;
    int length;


    public Cuboid(int width, int height, int length){
        super(ShapeName.CUBOID);
        this.width = width;
        this.height = height;
        this.length = length;
    }

    @Override
    public double getVolume() {
        return (width * length * height);
    }

    @Override
    public double getSurfaceArea() {
        return (2 * (width * length + length * height + width * height));
    }
}
