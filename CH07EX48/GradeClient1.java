package CH07EX48;

public class GradeClient1 {
    public static void main(String[] args) {

        Grade1 g = new Grade1('A');
        System.out.println("The letter grade is: " + g.getLetterGrade());

    }
}

/* What is the error, and how did you fix it? */
/* Write your solution here */
/*I fixed it by changing ("A") to ('A') */