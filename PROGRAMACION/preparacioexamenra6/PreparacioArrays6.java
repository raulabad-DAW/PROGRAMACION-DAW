package PreparacioExamenRA6;

public class PreparacioArrays6 {
    public static void main(String[] args) {
        int[] arr ={1, 2, 3, 4, 5};
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }
        System.out.println();
        int ultim = arr[arr.length-1];
        for (int i = arr.length-1; i >0; i--) {
            arr[i]= arr[i-1];
        }
        arr[0]=ultim;
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }
        System.out.println();
    }
}
