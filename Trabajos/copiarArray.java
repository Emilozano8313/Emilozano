import java.util.Arrays;

public class copiarArray {
    public static void main(String[] args) {
        
        int[] a = {1,2,3,4};
        int[] b = Arrays.copyOf(a, 5);
        System.out.println(Arrays.toString(b));
        
    }
}
