package quiz_1;

public class Cube extends Object3D {
    int side;
    boolean isRound;

    public Cube(int side, boolean isRound){
        super(ShapeName.CUBE);
        this.side = side;
        this.isRound = isRound;
    }

    @Override
    public double getVolume() {
        return (Math.pow(3, side));
    }

    @Override
    public double getSurfaceArea() {
        return (6 * Math.pow(2, side));
    }
}
