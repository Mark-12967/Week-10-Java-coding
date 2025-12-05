package CH07EX53;

enum Seasons { Winter, Spring, Summer, Fall };

public class test {

        public static void main(String[] args) {
            Seasons s = Seasons.Spring;
            if(s.equals(Seasons.Winter)){
                System.out.println("It is cold");
            }
            else{
                System.out.println("The weather is fine");
            }
        

    }
}
/* What is the error, and how did you fix it? */
/* Write your solution here */
/*I fixed it by using Season.Winter. Enum constant Winter must be qualified with its enum type. */