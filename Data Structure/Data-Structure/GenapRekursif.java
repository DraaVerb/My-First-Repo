public class GenapRekursif {

    static void genap(int a, int b) {
        if (a > b) {
            return; 
        }

        if (a % 2 == 0) {
            System.out.print(a + " ");
        }

        genap(a + 1, b); 
    }

    public static void main(String[] args) {
        genap(5, 15);
    }
}