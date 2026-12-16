<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2484 — Count Palindromic Subsequences

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2484** | 🔴 Hard | String, Dynamic Programming | [`Solution2484_CountPalindromicSubsequences_Approach1.java`](./Solution2484_CountPalindromicSubsequences_Approach1.java) · [`Solution2484_CountPalindromicSubsequences_Approach2.java`](./Solution2484_CountPalindromicSubsequences_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-palindromic-subsequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string of digits `s`, return _the number of**palindromic subsequences** of_ `s` _having length_`5`. Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Note:**

  * A string is **palindromic** if it reads the same forward and backward.
  * A **subsequence** is a string that can be derived from another string by deleting some or no characters without changing the order of the remaining characters.



**Example 1:**
    
    
    **Input:** s = "103301"
    **Output:** 2
    **Explanation:** 
    There are 6 possible subsequences of length 5: "10330","10331","10301","10301","13301","03301". 
    Two of them (both equal to "10301") are palindromic.
    

**Example 2:**
    
    
    **Input:** s = "0000000"
    **Output:** 21
    **Explanation:** All 21 subsequences are "00000", which is palindromic.
    

**Example 3:**
    
    
    **Input:** s = "9999900000"
    **Output:** 2
    **Explanation:** The only two palindromic subsequences are "99999" and "00000".
    

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s` consists of digits.

---

## ☕ Java Solutions

### 💡 Approach 1: 3D prefix and suffix arrays — [`Solution2484_CountPalindromicSubsequences_Approach1.java`](./Solution2484_CountPalindromicSubsequences_Approach1.java)

#### 📝 Explanation

**Intuition**

Just use prefix array to hold the possible (i, j) counts in left of given kth position and a suffix array to hold (j, i) counts in right of the same kth position in string.

**Complexity**

- Time complexity:
O(100 * N)

- Space complexity:
O(100 * N) + O(10)

_Explanation source: [original post](https://leetcode.com/problems/count-palindromic-subsequences/solutions/6194160/)_

```java
import java.util.*;

public class Solution2484_CountPalindromicSubsequences_Approach1 {
    private static final int MOD = (int) 1e9 + 7;

    public int countPalindromes(String s) {
        int n = s.length();

        if(n < 5) {
            return 0;
        }

        long[][][] prefixDp = new long[n][10][10];
        long[][][] suffixDp = new long[n][10][10];
        long[] numCounts = new long[10];

        for(int i = 0; i < n; i++) {
            int currNum = s.charAt(i) - '0';
            if(i > 0) {
                // copying previous (j, k) count to next i to carry forward the (i, j) counts to next i
                for (int j = 0; j < 10; j++) {
                    for (int k = 0; k < 10; k++) {
                        prefixDp[i][j][k] = prefixDp[i-1][j][k];
                    }
                }
            }
            // append currNum to k to form a string of length 2, so in total strings will be count of currNums
            for(int k = 0; k < 10; k++) {
                prefixDp[i][k][currNum] += numCounts[k];
            }
            numCounts[currNum]++;
        }

        numCounts = new long[10];
        for(int i = n-1; i >= 0; i--) {
            if(i < n-1) {
                // copying next (j, k) count to previous i to carry forward the (i, j) counts to prev i
                for (int j = 0; j < 10; j++) {
                    for (int k = 0; k < 10; k++) {
                        suffixDp[i][j][k] = suffixDp[i+1][j][k];
                    }
                }
            }
            int currNum = s.charAt(i) - '0';
            // append currNum to k to form a string of length 2, so in total strings will be count of currNums
            for(int k = 0; k < 10; k++) {
                suffixDp[i][currNum][k] += numCounts[k];
            }
            numCounts[currNum]++;
        }

        long ans = 0;
        for(int i = 2; i < n-2; i++) {
            for(int j = 0; j < 10; j++) {
                for(int k = 0; k < 10; k++) {
                    // left of i is (j, k) which is matched with right of i which is (k, j)
                    ans = (ans + prefixDp[i-1][j][k] * suffixDp[i+1][k][j]) % MOD;
                }
            }
        }

        return (int) ans % MOD;
    }

}
```

### 💡 Approach 2: full prefix sweeps -> streaming (rolling) -> layered dp | 100% — [`Solution2484_CountPalindromicSubsequences_Approach2.java`](./Solution2484_CountPalindromicSubsequences_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-palindromic-subsequences/solutions/7044465/)_

```java
import java.util.*;

public class Solution2484_CountPalindromicSubsequences_Approach2 {
    private static final int MOD = (int) 1e9 + 7;

    private char[] digits;
    private int length;

    public int countPalindromes(String s) {
        length = s.length();

        if (length < 5) {
            return 0;
        }

        digits = s.toCharArray();

        return layered();
    }

    private int layered() {
        // singles[d]: how many times digit 'd' has occurred so far
        long[] singles = new long[10];

        // pairs[d][j]: number of 2-digit subsequences 'j d' seen so far
        long[][] pairs = new long[10][10];

        // triplets[j][k]: number of 3-digit subsequences 'j k _'
        long[][] triplets = new long[10][10];

        // palindromeCandidates[j]: number of 4-length subsequences 'j k _ k' waiting to be completed with j
        long[] palindromeCandidates = new long[10];

        long result = 0;

        for (char c : digits) {
            int digit = c - '0';

            // accumulate complete palindromes of the form 'd _ _ _ d'
            result += palindromeCandidates[digit];

            //promote all the 3-lengths sequences into almost ready palindrome candidate in the form of 'j d _ d'
            for (int j = 0; j < 10; j++) {
                palindromeCandidates[j] += triplets[j][digit];
            }

            result = result;

            // promote all 2-digit subsequences 'j k' into 3-length subsequences of form 'j k d' where d is a middle digit 
                //for the futurepalindrome
            for (int j = 0; j < 10; j++) {
                for (int k = 0; k < 10; k++) {
                    triplets[j][k] += pairs[j][k];
                }
            }

            result = result;

            // build 2-digit subsequences by appending current digit to earlier single digits
            for (int j = 0; j < 10; j++) {
                pairs[j][digit] += singles[j];
            }

            result = result;

            // record the occurrence of current digit
            singles[digit]++;
        }

        return (int) (result % MOD);
    }

    private int streaming() {
        int result = 0;

        // build suffix pair counts (right side)
        int[] freqRight = new int[10];
        int[][] rightPairs = new int[10][10];

        for (int i = length - 1; i >= 0; i--) {
            int curr = digits[i] - '0';
            for (int a = 0; a < 10; a++) {
                rightPairs[curr][a] += freqRight[a];
            }
            freqRight[curr]++;
        }

        int[] freqLeft = new int[10];
        int[][] leftPairs = new int[10][10];

        // sweep through middle candidates and compute result
        for (int i = 0; i < length; i++) {
            int curr = digits[i] - '0';

            freqRight[curr]--;

            // remove s[i] from right frequencies (we are now at center)
            for (int a = 0; a < 10; a++) {
                rightPairs[curr][a] -= freqRight[a];
            }

            //accumulate the result
            for (int a = 0; a < 10; a++) {
                for (int b = 0; b < 10; b++) {
                    result = (int) ((result + (long) leftPairs[a][b] * rightPairs[b][a]) % MOD);
                }
            }

            // add s[i] to the left frequencies as we're moving past it next
            for (int a = 0; a < 10; a++) {
                leftPairs[a][curr] += freqLeft[a];
            }

            freqLeft[curr]++;
        }

        return result;
    }

    private int fullSweeps() {
        int[][][] left = new int[length][10][10]; // left[i][a][b] = number of a,b digits pairs to the left of index i
        int[][][] right = new int[length][10][10]; // right[i][a][b] = number of a,b digits pairs to the right of index i (backwards), so a after b in the source sequence
        preprocess(left, right);

        int result = 0;

        for (int middle = 2; middle < length - 2; middle++) {
            for (int a = 0; a < 10; a++) {
                for (int b = 0; b < 10; b++) {
                    result = (int) ((result + (long) left[middle - 1][a][b] * right[middle + 1][b][a]) % MOD);
                }
            }
        }

        return result;
    }

    private void preprocess(int[][][] left, int[][][] right) {
        int[] freq = new int[10];

        for (int i = 0; i < length; i++) {
            int digit = digits[i] - '0';

            if (i > 0) {
                for (int a = 0; a < 10; a++) {
                    for (int b = 0; b < 10; b++) {
                        left[i][a][b] = left[i - 1][a][b];

                        if (digit == b) {
                            left[i][a][b] += freq[a];
                        }
                    }
                }
            }
            freq[digit]++;
        }

        freq = new int[10];

        for (int i = length - 1; i >= 0; i--) {
            int digit = digits[i] - '0';

            if (i < length - 1) {
                for (int a = 0; a < 10; a++) {
                    for (int b = 0; b < 10; b++) {
                        right[i][b][a] = right[i + 1][b][a];

                        if (digit == b) {
                            right[i][b][a] += freq[a];
                        }
                    }
                }
            }
            freq[digit]++;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2484_CountPalindromicSubsequences_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2484_count_palindromic_subsequences/java/Solution2484_CountPalindromicSubsequences_Approach1Test.java)
- [`Solution2484_CountPalindromicSubsequences_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2484_count_palindromic_subsequences/java/Solution2484_CountPalindromicSubsequences_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
