public class insert_ele_at_idx {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6};
        int newElement = 3;
        int index = 2; 
        int[] newone = new int[arr.length + 1];

        for (int i = 0; i < index; i++) {
            newone[i] = arr[i];
        }

        newone[index] = newElement;

        for (int i = index; i < arr.length; i++) {
            newone[i + 1] = arr[i];
        }

        System.out.print("after " + index + ": ");
        for (int num : newone) {
            System.out.print(num + " ");
        }
    }
}
