public class del_at_idx {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int index = 2; 
        int[] newone = new int[arr.length - 1];

        for (int i = 0; i < index; i++) {
            newone[i] = arr[i];
        }

        for (int i = index + 1; i < arr.length; i++) {
            newone[i - 1] = arr[i];
        }

        System.out.print("After deleting at index " + index + ": ");
        for (int num : newone) {
            System.out.print(num + " ");
        }
    }
}
