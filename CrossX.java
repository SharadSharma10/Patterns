public class CrossX {
    public static void main(String[] args) {
        int n = 7; // odd for symmetry
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j == i || j == (n-1-i)) System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }
    }
}
