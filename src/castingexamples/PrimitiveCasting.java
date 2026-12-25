package castingexamples;

public class PrimitiveCasting {
    /*
    * widening(Implicit) => casting from smaller datatype
    * into larger datatype. automatic by java because there
    * is no risk of data loss.
    *
    * Order of datatypes =>
    *   byte -> short -> char -> int -> long -> float -> double
    *
    * Example =>
    *   double number = 800000;
    *
    * Narrowing(Explicit) => casting from larger datatype into
    * smaller datatype. need to be cast manually. data loss may
    * possible.
    *
    * Order of datatypes =>
    *   double -> float -> long -> int -> char -> short -> byte
    *
    * Example =>
    *   byte age = (byte) 180;
     */

    //implicit casting
    double number = 800000;

    //explicit casting
    byte age = (byte) 180;

    char c = 65535;
    short charValue = (short) c;

    //    8    = 105 - 97
    int result = 'i' - 'a';

}
