/**
 * OOPSBannerApp UC3 OOPS Banner Application (Use Case 3)
 *
 * This class extends the functionality of Use Case 2 by improving the way the "OOPS" banner
 * is constructed and displayed. It focuses on enhancing code readability and efficiency
 * by utilizing the String.join() method to create each line of the banner. This approach
 * overcomes the drawbacks of using the + operator for string concatenation, which can lead
 * to code inefficiency due to the creation of multiple intermediate String objects in memory.
 *
 * @author Developer
 * @version 3.0
 */
public class OOPSBannerApp {
    // Main method to run the banner display
    // Construct each line using String.join() method for better readability and efficiency.
    public static void main(String[] args) {
        System.out.println(String.join("", "   *** ", "   *** ", " ****** ", "  ***** "));
        System.out.println(String.join("", " ** ** ", " ** ** ", " ** ** ", " ** ** "));
        System.out.println(String.join("", " ** ** ", " ** ** ", " ** ** ", " ** "));
        System.out.println(String.join("", " ** ** ", " ** ** ", " ****** ", "  ***** "));
        System.out.println(String.join("", " ** ** ", " ** ** ", " ** ", "      ** "));
        System.out.println(String.join("", " ** ** ", " ** ** ", " ** ", " ** ** "));
        System.out.println(String.join("", "   *** ", "   *** ", " ** ", "  ***** "));
    }
}