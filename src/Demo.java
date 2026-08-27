public class Demo {
    public static void main(String arg[]) {
        int n = 5;

        for (int i = 0; i < n; i++) {
            // Print leading spaces
            for (int j = 0; j <= i; j++) {
                System.out.print("*   ");
            }
//            // Print asterisks
//            for (int j = i; j < n; j++) {
//                System.out.print("*   ");
//            }
            System.out.println();
        }
    }
}
