public class OopsBannerApp {

    public static void main(String[] args) {

        // Banner stored in String Array
        String[] banner = {
            "************************************",
            "*                                  *",
            "*        WELCOME TO UC4 APP        *",
            "*                                  *",
            "************************************"
        };

        // Printing banner using Enhanced For Loop
        for (String line : banner) {
            System.out.println(line);
        }

       
        System.out.println("Banner displayed successfully using Array and Loop!");
    }
}