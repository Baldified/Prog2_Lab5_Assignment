public class Utils {
    static public boolean macicSquareCheck(int[][] arr) {
        int firstVSum = 0;
        int firstHSum = 0;
        int diagonalR = 0;
        int diagonalL = 0;
        boolean isMagic = true;
        boolean firstRun = true;

        for (int i = 0; i < arr.length && isMagic; i++) {
            int currentSumV = 0;
            int currentSumH = 0;
            for (int k = 0; k < arr.length && isMagic; k++) {
                currentSumH += arr[i][k];
                currentSumV += arr[k][i];
            }
            if (firstRun) {
                firstHSum = currentSumH;
                firstVSum = currentSumV;
                firstRun = false;
            } else {
                if (currentSumH != firstHSum)
                    isMagic = false;
                if (currentSumV != firstVSum)
                    isMagic = false;
            }

            System.out.println(currentSumH + " " + currentSumV);
        }

        for (int i = 0; i < arr.length && isMagic; i++) {   //00 11 22 02 11 20
            diagonalR += arr[i][arr.length - 1 - i];
            diagonalL += arr[i][i];

        }
        System.out.println(diagonalL + " " + diagonalR);

        return isMagic;
    }


    static public int[][] magicSquareGen(int odd) {
        int[][] ms = new int[odd][odd];
        if (odd % 2 != 0) {
            int y = odd - 1;
            int x = odd / 2;
            ms[y][x] = 1;
            for (int i = 1; i < Math.pow(odd, 2); i++) {
                int nextY = (y + 1) % odd;
                int nextX = (x + 1) % odd;
                if (ms[nextY][nextX] == 0) {
                    y = nextY;
                    x = nextX;
                } else y = (y - 1) % odd;
                ms[y][x] = i + 1;
            }
        }
        return ms;
    }
}
