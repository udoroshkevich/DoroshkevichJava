package JavaTest;

import java.util.Scanner;

public class Numbers {
    public static void main(String[] args) {
        int[] nums = new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println("Четные числа: ");

        for (int i = 1; i < nums.length; i += 2){
            System.out.println(nums[i]);
        }
    }
}
