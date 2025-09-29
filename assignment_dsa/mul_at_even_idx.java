public class mul_at_even_idx {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int product = 3;

        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) {
                
                product *= arr[i];
            }
            
        }
        System.out.println("Product of elements at even indices: " + product);

    }
}