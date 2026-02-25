    public class BalikRekursif {

    static void balik(int[] arr, int index) {
        if (index < 0) {
            return; 
        }

        System.out.print(arr[index] + " ");
        balik(arr, index - 1); 
    }

    public static void main(String[] args) {
        int[] data = {1, 2, 3, 4, 5, 6};
        balik(data, data.length - 1);
    }
}