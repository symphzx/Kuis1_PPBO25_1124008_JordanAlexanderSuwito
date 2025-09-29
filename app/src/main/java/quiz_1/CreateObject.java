package quiz_1;

public class CreateObject{
    public static Sphere createObj(int radius){
        return new Sphere(radius);
    }
    public static Cylinder createObj(int radius, int height){
        return new Cylinder(radius, height);
    }
    public static Cuboid createObj(int width, int height, int length){
        return new Cuboid(width, height, length);
    }
    public static Cube createObj(int side, boolean isRound){
        return new Cube(side, isRound);
    }
}