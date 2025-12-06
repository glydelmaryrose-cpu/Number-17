
/**
 * Write a description of class Number17 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Number17
{
   public static void main(String[] args) {
        int[] array = {1, 5, 61, 54, 12, 5};
      
        if (array.length < 2) {
            System.out.println("Not enough elements");
           
        } else {
            int first = Integer.MIN_VALUE;
            int second = Integer.MIN_VALUE;
           
            for (int num : array) {
                if (num > first) {
                    second = first;
                    first = num;
                   
                } else if (num > second && num != first) {
                    second = num;
                }
            }
            System.out.println("Second highest: " + second);
        }
    }
}
