package semester1.practice10.Task1PolymorphicShapesAndTransforms;

public interface Scalable2D {
    double MIN_SCALE_FACTOR = 0.1; // неявно public static final

    void scale(double factor);
}
