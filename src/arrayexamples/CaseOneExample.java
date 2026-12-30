package arrayexamples;

public class CaseOneExample {
    public static void main(String[] args) {
        //datatype[] arrReferenceName = new datatype[size];
        //array initialized with datatype default values
        //here integer datatype default value is 0
        int[] ageOfStudents = new int[10]; //[0, 0, .., 0]

        //insert elements into ages
        //index of 1st student is 0
        //index of 2nd student is 1 and so on...
        //because array index starts with 0
        ageOfStudents[0] = 21;
        ageOfStudents[1] = 23;

        //printing element from array
        System.out.println("age of first student = "+ageOfStudents[0]);
    }
}
