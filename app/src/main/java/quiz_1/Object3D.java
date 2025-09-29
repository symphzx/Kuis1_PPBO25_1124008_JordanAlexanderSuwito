package quiz_1;

public abstract class Object3D {
    ShapeName shapeName;

    public Object3D (ShapeName name){
        this.shapeName = name;
    }

    public abstract double getVolume();

    public abstract double getSurfaceArea();
}
