package com.example;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
public class Main {
    public static void findPair(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        //sorts array in ascending order
        Arrays.sort(nums);
        while (low < high)
        {
            if(nums[low]+ nums[high] == target)
            {
                System.out.printf("Pair (%d, %d)",nums[low],nums[high]);
                return;
            }
            if(nums[low]+nums[high]<target)
            {
                // increase low if the total is less than needed sum
                low++;
            }
            else
            {
                //decrease high if total is more than needed sum
                high--;
            }
        }
        System.out.println("Not found");
    }
    public static void findPairHash1(int[] nums, int target)
    {
        //initializes a empty HashMap
        Map<Integer, Integer> map = new HashMap<>();
        // go through each element
        for (int i = 0; i < nums.length; i++)
        {
            //check if pair (nums[i],target-num[i]) is real
            if (map.containsKey(target - nums[i]))
            {
                System.out.printf("Pair found (%d,%d)",
                nums[map.get(target - nums[i])], nums[i]);
                return;
            }
            //store index of current element in the map
            map.put(nums[i],i);
        }
        System.out.println("Not found");
    }
    public static void main (String[] args)
    {
        int[] nums = { 8, 7, 2, 5, 3, 1 };
        int target = 10;
 
        findPair(nums, target);
        findPairHash1(nums, target);

    }
}