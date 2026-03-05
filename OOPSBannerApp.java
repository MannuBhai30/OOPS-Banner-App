/**
 * OOPSBannerApp UC5 Render OOPS as Banner using Inline Array Initialization
 *
 * This use case extends UC4 by defining and populating the String array in a more
 * concise way at the time of declaration using String.join() method to create each
 * line of the banner. This further enhances code readability and maintainability.
 *
 * @author Developer
 * @version 5.0
 */
public class OOPSBannerApp {
    public static void main(String[] args) {
        // Define String Array variable to hold the OOPS banner lines and populate it inline
        // Each line represents a row in the banner for the letters O, O, P, S
        String[] lines = {
            String.join("", "   *** ", "   *** ", " ****** ", "  ***** "),
            String.join("", " ** ** ", " ** ** ", " ** ** ", " ** ** "),
            String.join("", " ** ** ", " ** ** ", " ** ** ", " ** "),
            String.join("", " ** ** ", " ** ** ", " ****** ", "  ***** "),
            String.join("", " ** ** ", " ** ** ", " ** ", "      ** "),
            String.join("", " ** ** ", " ** ** ", " ** ", " ** ** "),
            String.join("", "   *** ", "   *** ", " ** ", "  ***** ")
        };

        // Use a loop to print each line of the banner to create the visual effect
        for (String line : lines) {
            System.out.println(line);
        }
    }
}