package arrayexamples;

public class CaseTwoExample {
    public static void main(String[] args) {
        //datatype[] arrReferenceName = {value1, value2, ...};
        //array initialized directly to values
        int[] ageOfStudents = {21, 23, 45, 25};

        //updating the age of 3rd student
        //index of 3rd student is 2 because array index starts with 0
        ageOfStudents[2] = 24;

        //printing element from array
        System.out.println("age of third student = "+ageOfStudents[2]);
    }
}
