[← Back to Backtracking](../../README.md)

# 🧩 #949 — Largest Time for Given Digits (Python)

## 📖 Problem Statement

Given an array `arr` of 4 digits, find the latest 24-hour time that can be made using each digit **exactly once**.

24-hour times are formatted as `"HH:MM"`, where `HH` is between `00` and `23`, and `MM` is between `00` and `59`. The earliest 24-hour time is `00:00`, and the latest is `23:59`.

Return _the latest 24-hour time in`"HH:MM"` format_. If no valid time can be made, return an empty string.

**Example 1:**
    
    
    **Input:** arr = [1,2,3,4]
    **Output:** "23:41"
    **Explanation:** The valid 24-hour times are "12:34", "12:43", "13:24", "13:42", "14:23", "14:32", "21:34", "21:43", "23:14", and "23:41". Of these times, "23:41" is the latest.
    

**Example 2:**
    
    
    **Input:** arr = [5,5,5,5]
    **Output:** ""
    **Explanation:** There are no valid 24-hour times as "55:55" is not valid.
    

**Constraints:**

  * `arr.length == 4`
  * `0 <= arr[i] <= 9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0949_LargestTimeForGivenDigits_test.py`](../../../../../../test/python/backtracking/lc_0949_largest_time_for_given_digits/Solution0949_LargestTimeForGivenDigits_test.py)

### 🐍 Python 1: O(1) APPROACH AND VERY INTUITIVE — [`Solution0949_LargestTimeForGivenDigits.py`](./Solution0949_LargestTimeForGivenDigits.py)

#### 📝 Explanation

**Intuition**

THIS IS JUST AN APPLICATION OF PERMUTATION ALGO

**Approach**

(PRE REQUISITE): YOU SHOULD KNOW HOW TO GENERATE ALL PERMUTATIONS EITHER BY BACKTRACKING OR SWAPPING METHOD

APPROACH IS TO SORT THE ARRAY IN DESCENDING ORDER AND THEN CREATE PERMUTATIONS, THIS WILL HELP US REACH THE ANSWER FAST

**Complexity**

- Time complexity:
O(1)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/largest-time-for-given-digits/solutions/6616457/)_

```python
class Solution0949_LargestTimeForGivenDigits:

    def largestTimeFromDigits(self, arr: List[int]) -> str:
        #TAKE THE MINIMUM TIME POSSIBLE
        self.maxTime = "00:00"

        #TAKE A STATUS VARIABLE WHICH WILL TELL US IF WE FOUND OUR ANSWER OR NOT
        self.stat = False

        # APPROACH IS TO SORT THE ARRAY IN DESCENDING ORDER AND THEN CREATE PERMUTATIONS, THIS WILL HELP US REACH THE ANSWER FAST
        Map  ={}
        arr.sort(reverse=True)
        for i in range(len(arr)):
            Map[i]=0

        def perm(ans):
            if len(ans)==4:
                hr = ''.join(ans[:2])
                mm = ''.join(ans[2:])
                time = hr+':'+mm
                t1 = int(hr)
                t2 = int(mm)
                if t1<=23 and t2<=59:
                    #IF TIME IS VALID ONLY THEN COMPARE
                    if t1>=int(self.maxTime[:2]):
                        if t2>=int(self.maxTime[3:]):
                            self.maxTime = time
                            self.stat = True

                return

            # RETURN IF WE FOUND OUR ANSWER
            if self.stat == True:
                return

            for i in range(0, len(arr)):
                if Map[i]!=1:
                    Map[i]=1
                    ans.append(str(arr[i]))
                    perm(ans)
                    # RETURN IF WE FOUND OUR ANSWER
                    if self.stat == True:
                        return
                    Map[i]=0
                    ans.pop()
        perm([])

        if self.maxTime!="00:00" or(self.maxTime=="00:00" and self.stat==True):
            return (self.maxTime)
        else:
            return ""
```
