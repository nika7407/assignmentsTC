package hexlet.code;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int amountOfNumbers = 1000000;

        Random random = new Random();
        Double[] array = new Double[amountOfNumbers];

        for (int i = 0; i < amountOfNumbers; i++) {
            double number = random.nextDouble(1, 100);
            //just rounding numbers
            array[i] = (double) Math.round(number * 1000d) / 1000d;
        }

        System.out.println("Before:");
        for (Double number : array) {
            System.out.println(number);
        }

        mergeSort(array);

        System.out.println("\nafter:");
        for (Double number : array) {
            System.out.println(number);
        }


    }

    //INDEX   0 1 2  3  4  5
    //        5 1 6 13 61 55

    //      0 1 2    0 1  2
    //      5 1 6   13 61 55

    public static void mergeSort(Double[] array) {
        int length = array.length;
        int middle = length / 2;

        if (length == 1) {
            return;
        }

        Double[] leftArray = new Double[middle];
        Double[] rightArray = new Double[length - middle];

        System.arraycopy(array, 0, leftArray, 0, middle);
        System.arraycopy(array, middle, rightArray, 0, length - middle);

        mergeSort(leftArray);
        mergeSort(rightArray);

        sortMerge(array, leftArray, rightArray);
    }


    //  3 5 6 7 12   3 9 12 20
    //           \ /
    //            |
    //     3 5 6 7 9 12 12 20

    //  5      10  12

    public static void sortMerge(Double[] fullArray,
                                 Double[] leftArray,
                                 Double[] rightArray) {

        int l = 0, r = 0, f = 0;

        while (l < leftArray.length && r < rightArray.length) {
            if (leftArray[l] <= rightArray[r]) {
                fullArray[f] = leftArray[l];
                l++;
            } else {
                fullArray[f] = rightArray[r];
                r++;
            }
            f++;
        }

        // from left
        while (l < leftArray.length) {
            fullArray[f] = leftArray[l];
            l++;
            f++;
        }

        // from right
        while (r < rightArray.length) {
            fullArray[f] = rightArray[r];
            r++;
            f++;
        }
    }


}