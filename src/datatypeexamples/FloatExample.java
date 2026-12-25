package datatypeexamples;

public class FloatExample {
    /*
     * float datatype declared using float keyword.
     * float take 4 bytes of space to store data
     * float number declaration need to add f or F suffix
     * to the value. the decimal precisions are 6–7 digits
     *1. Negative range: -3.4028235 × 10³⁸ to -1.4 × 10⁻⁴⁵
     *2. Zero: 0.0f
     *3. Positive range: 1.4 × 10⁻⁴⁵ to 3.4028235 × 10³⁸
     * the variable declaration in float as given
     * =1st way=
     *   float variable_name;
     *
     * =2nd way=
     *  float variable_name = value;
     *
     * 32 bits (4 bytes) adhering to the
     * IEEE 754 single-precision standard
     */

    float balance;
    float number = 0.2839f;

    // Smallest positive non-zero value (equivalent to Float.MIN_VALUE)
    float smallestPositive = 1.4e-45f;

    // Largest positive value (equivalent to Float.MAX_VALUE)
    float maxVal = 3.4028235e38f;

    // Lowest possible negative value (equivalent to -Float.MAX_VALUE)
    float minNegative = -3.4028235e38f;

}
