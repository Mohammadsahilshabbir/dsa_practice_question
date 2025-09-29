public class insert_ele_beg {
    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 5, 6};
        int newElement = 1;

        int[] newone = new int[arr.length + 1];
        newone[0] = newElement;

        for (int i = 0; i < arr.length; i++) {
            newone[i + 1] = arr[i];
        }

        System.out.print("Array after inserting element at the beginning: ");
        for (int num : newone) {
            System.out.print(num + " ");
        }
    }
}
