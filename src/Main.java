import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[][] arr = new int[][]{
                {4, 9, 2},
                {3, 5, 7},
                {8, 1, 6}
        };

        System.out.println(Utils.macicSquareCheck(arr));

        System.out.println(Arrays.deepToString(Utils.magicSquareGen(3)));
    }
}
