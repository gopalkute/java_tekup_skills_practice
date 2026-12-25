package datatypeexamples;

public class CharExample {
    /*
     * char datatype declared using char keyword.
     * char take 2 bytes of unsigned space to store data
     * its range from 0 to 65535
     * the variable declaration in char as given
     * =1st way=
     *   char variable_name;
     *
     * =2nd way=
     *  char variable_name = value;
     *
     * =3rd way=
     *  char variable_name = 'character_symbol_or_letter';
     */

    // 1. Character literal (single quotes)
    char letter = 'A';

    // 2. Integer literal (0 to 65535)
    char letterFromInt = 65;        // Also 'A'
    char maxChar = 65535;           // Maximum value

    // 3. Unicode escape sequence (hexadecimal)
    char letterFromUnicode = '\u0041'; // Also 'A'

}
