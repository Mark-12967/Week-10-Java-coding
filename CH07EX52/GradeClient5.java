package CH07EX52;
public class GradeClient5 {
    public static void main(String[] args) {

        Grade5 g5 = new Grade5(95);
        System.out.println(g5.getGrade());

    }
}

/* What is the error, and how did you fix it? */
/* Write your solution here */
/*Constructor parameter shadowed the instance variable, so numberGrade was never set. Fixed by using this.numberGrade = numberGrade. */