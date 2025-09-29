public class del_at_beg {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int[] newone = new int[arr.length - 1];

        for (int i = 1; i < arr.length; i++) {
            newone[i - 1] = arr[i];
        }

        System.out.print("After deleting : ");
        for (int num : newone) {
            System.out.print(num + " ");
        }
    }
}
