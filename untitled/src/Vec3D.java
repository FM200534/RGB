public class Vec3D {

    protected double x;
    protected double y;
    protected double z;

    public Vec3D(double x,
                 double y,
                 double z) {

        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Vec3D add(Vec3D v) {

        return new Vec3D(
                x + v.x,
                y + v.y,
                z + v.z
        );
    }

    public Vec3D mul(double k) {

        return new Vec3D(
                x * k,
                y * k,
                z * k
        );
    }

    @Override
    public String toString() {

        return "("
                + x + ", "
                + y + ", "
                + z + ")";
    }
}