public class insert_ele_at_end {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int newElement = 6;

        int[] newone = new int[arr.length + 1];

        for (int i = 0; i < arr.length; i++) {
            newone[i] = arr[i];
        }

        newone[arr.length] = newElement;

        System.out.print("After : ");
        for (int num : newone) {
            System.out.print(num + " ");
        }
    }
}
