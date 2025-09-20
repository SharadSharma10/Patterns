public class ZigZag {
    public static void main(String[] args) {
        int n = 15; 
        int rows = 3;
        for (int r = 0; r < rows; r++) {
            for (int i = 1; i <= n; i++) {
                if (((i + r) % 4) == 0) System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }
    }
}
