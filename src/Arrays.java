public class Arrays {
    public static void main(String[] args) {
        // Single-dimensional array
        int[] singleDimArray = {10, 20, 30, 40, 50};
        System.out.println("Single-dimensional array elements:");
        for (int i = 0; i < singleDimArray.length; i++) {
            System.out.println("Element at index " + i + ": " + singleDimArray[i]);
        }

        // Multi-dimensional array
        int[][] multiDimArray = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("\nMulti-dimensional array elements:");
        for (int i = 0; i < multiDimArray.length; i++) {
            for (int j = 0; j < multiDimArray[i].length; j++) {
                System.out.println("Element at (" + i + "," + j + "): " + multiDimArray[i][j]);
            }
        }
    }
}
