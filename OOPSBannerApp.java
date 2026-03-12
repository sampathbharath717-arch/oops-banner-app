public class OOPSBannerApp {

    public static void main(String[] args) {

        // Define String Array to hold banner lines
        String[] lines = {
            String.join("", " ***   ***   ***   "),
            String.join("", " * *   * *   * *   "),
            String.join("", " ***   ***   ***   ")
        };

        // Print each line
        for (String line : lines) {
            System.out.println(line);
        }
    }
}