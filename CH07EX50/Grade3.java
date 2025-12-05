public class Grade3
{
    private char letterGrade;

    public Grade3( char lg)
    {
        letterGrade = lg;
    }
    public String toString()
    {
        return Character.toString(letterGrade);
    }
}
/* What is the error, and how did you fix it? */
/* Write your solution here */
/*the return wasnt returning the string so i change the letter grade into a string. */