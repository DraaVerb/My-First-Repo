public class GCDRekursif {

    static int gcd(int x, int y) {
        
        if (x < y) {
            return gcd(y, x);
        }

       
        if (x % y == 0) {
            return y;
        }

        
        return gcd(y, x % y);
    }

    public static void main(String[] args) {
        System.out.println(gcd(24, 18)); 
    }
}