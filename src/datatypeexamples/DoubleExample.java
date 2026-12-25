package datatypeexamples;

public class DoubleExample {
    /*
     * double datatype declared using double keyword.
     * double take 8 byte of space to store data
     * the suffix d or D is Optional(default type).
     * the decimal precisions are 15–16 digits
     *1. Negative range: -4.9 × 10⁻³²⁴ to -1.7976931348623157 × 10³⁰⁸
     *2. Zero: 0.0f
     *3. Positive range: 4.9 × 10⁻³²⁴ to 1.7976931348623157 × 10³⁰⁸
     * the variable declaration in double as given
     * =1st way=
     *   double variable_name;
     *
     * =2nd way=
     *  double variable_name = value;
     *
     * 64 bits (8 bytes) adhering to the
     * IEEE 754 double-precision standard.
     */

    double balance;
    double number = 0.28398373836;

    // Smallest positive non-zero value (equivalent to double.MIN_VALUE)
    double smallestPositive = 4.9e-324;

    // Largest positive value (equivalent to double.MAX_VALUE)
    double maxVal = 1.7976931348623157e308;

    // Lowest possible negative value (equivalent to -double.MAX_VALUE)
    double minNegative = -1.7976931348623157e308;

}
