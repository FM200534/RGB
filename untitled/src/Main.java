public class Main {

    public static void main(String[] args) {

        ColorRGB red =
                new ColorRGB(1,0,0);

        ColorRGB blue =
                new ColorRGB(0,0,1);

        ColorRGB purple =
                ColorRGB.mix(
                        red,
                        blue,
                        0.5
                );

        System.out.println(purple);
    }
}