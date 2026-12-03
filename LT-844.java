/*
Problem: 844. Backspace String Compare
Link: https://leetcode.com/problems/backspace-string-compare/

Approach:
1. Use two pointers:
   - i starts from the last index of string s.
   - j starts from the last index of string t.

2. Traverse both strings from right to left.

3. Handle backspaces in string s:
   - If the current character is '#', increment skipS.
   - If skipS > 0, skip the current character and decrement skipS.
   - Otherwise, we have found the next valid character.

4. Handle backspaces in string t:
   - Apply the same logic using skipT.

5. Compare the valid characters:
   - If both pointers are out of bounds, use a placeholder character '$'.
   - If the characters are different, return false.

6. Move both pointers one step backward and repeat.

7. If all valid characters match, return true.

Time Complexity: O(N + M)
Space Complexity: O(1)
*/

class Solution {
    public boolean backspaceCompare(String s, String t) {

        int i = s.length() - 1;
        int j = t.length() - 1;

        while (i >= 0 || j >= 0) {

            int skipS = 0;
            int skipT = 0;

            // Find the next valid character in s
            while (i >= 0) {

                if (s.charAt(i) == '#') {
                    skipS++;
                    i--;
                }
                else if (skipS > 0) {
                    skipS--;
                    i--;
                }
                else {
                    break;
                }
            }

            // Find the next valid character in t
            while (j >= 0) {

                if (t.charAt(j) == '#') {
                    skipT++;
                    j--;
                }
                else if (skipT > 0) {
                    skipT--;
                    j--;
                }
                else {
                    break;
                }
            }

            // Get the next valid characters
            char first = (i < 0) ? '$' : s.charAt(i);
            char second = (j < 0) ? '$' : t.charAt(j);

            // Compare both characters
            if (first != second) {
                return false;
            }

            i--;
            j--;
        }

        return true;
    }
}
