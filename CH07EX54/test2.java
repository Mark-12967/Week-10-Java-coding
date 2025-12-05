package CH07EX54;

enum Seasons { Winter, Spring, Summer, Fall };

public class test2 {
    public static void main(String[] args) {
        Seasons s= Seasons.Fall;
        System.out.println("The season is: " + s);
    }
}
/* What is the error, and how did you fix it? */
/* Write your solution here */
/*Autumn is undefined and I fixed it by assigning the enum value to a variable instead */