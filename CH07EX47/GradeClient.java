package CH07EX47;
public class GradeClient {
    public static void main(String[] args) {

        Grade g = new Grade('B');
        g.setLetterGrade ('A');
        System.out.println("The letter grade is: " + g.getLetterGrade());


    }
}

/* What is the error, and how did you fix it? */
/* Write your solution here */
/*I fix the error by adding a setter and removing the equal sign. */