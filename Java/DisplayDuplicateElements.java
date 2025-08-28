import java.util.Arrays;

public class DisplayDuplicateElements{
    public static void main(String [] args){
       int[] arr1 = {4, 2, 7, 4, 8, 2, 3, 7, 1};
        int num = arr1.length;

        int[] temp1 = new int[num];
        int newLength = 0;

        for (int i = 0; i < num; i++) {
            boolean isDuplicate = false;
            for (int j = 0; j < newLength; j++) {
                if (arr1[i] == temp1[j]) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                temp1[newLength++] = arr1[i];
            }
        }

        int[] newArray = Arrays.copyOf(temp1, newLength);

        System.out.println("Array after removing duplicates:");
        System.out.println(Arrays.toString(newArray));

}
}