/*
LeetCode Problem: https://leetcode.com/problems/beautiful-arrangement/

Question: 526. Beautiful Arrangement

Problem Statement: Suppose you have n integers labeled 1 through n. A permutation of those n integers perm (1-indexed) is considered a beautiful arrangement if for every i (1 <= i <= n), either of the following is true:

perm[i] is divisible by i.
i is divisible by perm[i].
Given an integer n, return the number of the beautiful arrangements that you can construct.

Example 1:
Input: n = 2
Output: 2
Explanation: 
The first beautiful arrangement is [1,2]:
    - perm[1] = 1 is divisible by i = 1
    - perm[2] = 2 is divisible by i = 2
The second beautiful arrangement is [2,1]:
    - perm[1] = 2 is divisible by i = 1
    - i = 2 is divisible by perm[2] = 1

Example 2:
Input: n = 1
Output: 1

Constraints:

1 <= n <= 15
 */

/*
Approach:
1. We are given an integer `n`, and we need to count the number of possible permutations 
   (arrangements) of numbers from 1 to n such that for every position `i` (1-indexed):
      • nums[i] % i == 0   OR   i % nums[i] == 0
   This property defines a "beautiful arrangement."

2. The problem is solved using **backtracking** (depth-first search with pruning).

3. Core Idea:
   - At each recursive step, we try to place available numbers into the current position.
   - Only numbers that satisfy the "beautiful" divisibility condition for that position are allowed.
   - Once a valid number is placed, we move to the next position.
   - When all positions are filled, we have found a valid beautiful arrangement.

4. Implementation Details:
   • We use an integer array `nums` containing numbers from 1 to n.
   • The recursive method `backtrack(nums, value)`:
        - `value` represents the current position being filled.
        - If `value == 0`, all positions are filled → increment `arrangements`.
        - Otherwise, iterate through numbers [1...value].
            - Swap each number into the `value`th position.
            - If it satisfies the divisibility condition, recurse to the next smaller position.
            - Backtrack by swapping the elements back to restore the array.
   • This swapping-based backtracking ensures all unique permutations are explored without extra space.

5. The algorithm prunes invalid paths early using the divisibility condition, 
   which significantly reduces unnecessary recursion.

6. This ensures:
   - Every possible valid permutation is counted exactly once.
   - Invalid arrangements are skipped efficiently.

Time Complexity: O(N!) in the worst case, but pruning reduces actual runtime drastically.
Space Complexity: O(N) for the recursion stack and array storage.
*/

package Backtracking.Medium;

public class _526_Beautiful_Arrangement {
   // Initialize the variable to store the total number of beautiful arrangements
   private static int arrangements;

   // Method to find the number of possible beautiful arrangements
   public static int countArrangement(int n) {
      // Initialize the array of size n + 1 to store numbers from 1 to n
      int[] nums = new int[n + 1];

      // Fill the array with values from 1 to n
      for (int i = 1; i <= n; i++) {
         nums[i] = i;
      }

      // Initialize the total arrangements count to zero
      arrangements = 0;

      // Start the recursive backtracking process to generate valid arrangements
      backtrack(nums, n);

      // Return the total count of beautiful arrangements
      return arrangements;
   }

   // Helper method to generate and count all valid beautiful arrangements
   private static void backtrack(int[] nums, int value) {
      // Base case: if all positions are filled, increment the arrangements count
      if (value == 0) {
         arrangements++;
         return;
      }

      // Iterate over all numbers in the current range
      for (int i = value; i > 0; i--) {
         // Swap the current number to the position being filled
         int temp = nums[i];
         nums[i] = nums[value];
         nums[value] = temp;

         // Check the beautiful condition for the current position
         // Proceed only if the divisibility condition holds
         if (nums[value] % value == 0 || value % nums[value] == 0) {
            // Recursively call the backtrack method for the next position
            backtrack(nums, value - 1);
         }

         // Restore the original order by swapping back to backtrack
         nums[value] = nums[i];
         nums[i] = temp;
      }
   }

   // Main method to test countArrangement
   public static void main(String[] args) {
      int n = 5;

      int result = countArrangement(n);

      System.out.print("The number of the beautiful arrangements is : " + result);
   }
}
