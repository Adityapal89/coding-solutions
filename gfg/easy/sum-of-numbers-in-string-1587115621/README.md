# Sum Numbers in String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string  **s** containing alphanumeric characters. You have to calculate the sum of all the numbers present in the string.

 **Examples:** 

```
Input: s = "1abc23"
Output: 24
Explanation: 1 and 23 are numbers in the string which is added to get the sum as 24.

```

```
Input: s = "geeks4geeks"
Output: 4
Explanation: 4 is the only number, so the sum is 4.
```

 **Constraints:** 
1 ≤ |s|≤ 105
The sum of Numbers ≤ 105

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T05:06:37.465Z  

```java
class Solution {
    public static int findSum(String s) {
        // code here
        int ans = 0;
        int num = 0;
        for(int i=0; i<s.length(); i++){
            int val = s.charAt(i);
            if(val < 97){
                num = num*10+s.charAt(i)-'0';
            }
            if(val >= 97){
                ans += num;
                num=0;
            }
        }
        
        return ans+num;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-of-numbers-in-string-1587115621/1)