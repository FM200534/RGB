public class ColorRGB extends Vec3D {

    public ColorRGB(double r,
                    double g,
                    double b) {

        super(r, g, b);
    }

    public static ColorRGB mix(
            ColorRGB c1,
            ColorRGB c2,
            double ratio) {

        Vec3D left =
                c1.mul(1 - ratio);

        Vec3D right =
                c2.mul(ratio);

        Vec3D result =
                left.add(right);

        return new ColorRGB(
                result.x,
                result.y,
                result.z
        );
    }
}