public class MarsWeight {

    public static void main(String[] args) {

        // variables declared at the top
        float earthWeightPatil = 60.0f;
        float marsGravityPatil = 0.38f;
        float marsWeightPatil;

        // calculation of Mars weight
        marsWeightPatil = earthWeightPatil * marsGravityPatil;
        System.out.println("Weight on Mars (float): " + marsWeightPatil);

        // assigning result to double
        double marsWeightDoublePatil = marsWeightPatil;
        System.out.printf("Weight on Mars (double): %.4f\n", marsWeightDoublePatil);

        // casting double to int
        int marsWeightIntPatil = (int) marsWeightDoublePatil;
        System.out.println("After casting to int: " + marsWeightIntPatil);

        // casting int to char
        char marsWeightCharPatil = (char) marsWeightIntPatil;
        System.out.println("After casting to char: " + marsWeightCharPatil);

        // math operation on char
        int resultPatil = marsWeightCharPatil + 5;
        System.out.println("Result after char math operation: " + resultPatil);

    }
}
