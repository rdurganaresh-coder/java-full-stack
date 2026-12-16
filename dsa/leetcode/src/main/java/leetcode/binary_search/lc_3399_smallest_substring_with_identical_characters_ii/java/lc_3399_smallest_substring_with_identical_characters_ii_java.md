<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3399 — Smallest Substring With Identical Characters II

### *Binary Search · String, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3399** | 🔴 Hard | String, Binary Search | [`Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach1.java`](./Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach1.java) · [`Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach2.java`](./Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach2.java) · [`Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3.java`](./Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/smallest-substring-with-identical-characters-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary string `s` of length `n` and an integer `numOps`.

You are allowed to perform the following operation on `s` **at most** `numOps` times:

  * Select any index `i` (where `0 <= i < n`) and **flip** `s[i]`. If `s[i] == '1'`, change `s[i]` to `'0'` and vice versa.



You need to **minimize** the length of the **longest** substring of `s` such that all the characters in the substring are **identical**.

Return the **minimum** length after the operations.

**Example 1:**

**Input:** s = "000001", numOps = 1

**Output:** 2

**Explanation:**

By changing `s[2]` to `'1'`, `s` becomes `"001001"`. The longest substrings with identical characters are `s[0..1]` and `s[3..4]`.

**Example 2:**

**Input:** s = "0000", numOps = 2

**Output:** 1

**Explanation:**

By changing `s[0]` and `s[2]` to `'1'`, `s` becomes `"1010"`.

**Example 3:**

**Input:** s = "0101", numOps = 0

**Output:** 1

**Constraints:**

  * `1 <= n == s.length <= 10^5`
  * `s` consists only of `'0'` and `'1'`.
  * `0 <= numOps <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Explained | Java | 100% faster 🔥 |  Time complexity n * log(n) * log (n) |  SC O (1) — [`Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach1.java`](./Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We can observe one thing here, once you reach the answer ( minimum length say X )
all the lengths smaller than X are invalid for our answer.
Also all the lengths greater than X will always contains our answer length.

So lets suppose there is one function which takes the arbitrary length, input string and number of operations that can be performed. Somehow it will evaluate and will return you true if the length is valid else false.

**Approach**

<!-- Describe your approach to solving the problem. -->
Suppose you have "0000000" 7 identical characters, for one operation, minimum length of identical characters will become 3 (0001000), and if two operations performed then minimum length of identical characters will become 2 (0010100). In general minimum identical length after performing k operations will be length // (k + 1);

We will apply the binary search over the possible length of identical characters. l = 1 and r = length of string.

We will define a function isValidLength(len, chars, operations to perform).

To implement isVlaidLength.
First we will check if len is 1, that means the final string will be alternating in nature, so we will handle this case separately.

Else if `len` is greater than 1.
1. Count the length of identical characters `reps`.
2. if `reps` <= `len`, no need to perform any operations on it.
3. If `reps` > `len`, this len will be invalid if we can not reduce `reps` to less than or equal to `len` after performing the operations optimally.
4. Perform the operations on the `reps` found in step 3. We will try to spend minimum number of operations to make it valid. Used another binary seach function to get the minimum opearation count so that the current `reps` becomes valid.
5. Next, we will update the remaining operations and at any point remaining operations becomes `-ve` we will return `false`.
6. Else return `true`

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
minLenth function is performing a binary search on length so,O log(n) from this.
Next isValidLength function taking linear time for counting the reps and then on each invalid reps it performs another binary search to get minimum operation to make the reps valid. So O nlog(n) from this.

**Overval: O (n * log(n) * log(n));**

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
**O (1)**

The conversion of string to chars not being considered in space complexity as it is not required and done for easy access of characters otherwise input string can also be used.

_Explanation source: [original post](https://leetcode.com/problems/smallest-substring-with-identical-characters-ii/solutions/6177357/)_

```java
import java.util.*;

public class Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach1 {
    public int minLength(String s, int k) {
        char chars[] = s.toCharArray();
        int l = 1;
        int r = s.length();
        int ans = 0;

        while(l <= r ) {
            int mid = ( r + l) >> 1;
            if(isValidLength(mid, chars, k)) {
                ans = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return ans;
    }

   boolean isValidLength(int len, char chars[], int ops) {
    if(len == 1) {
       return alternatingString(chars, ops);
    }
    int idx = 0;
    while(idx < chars.length) {
        int reps = identicalCharacters(chars, idx); // gives the length of repeating ch
        int used = performOperations(len, reps, ops);
        ops = ops - used;
        if(ops < 0) {
            return false;
        }
        idx += reps;
    }
    return true;
  }

  int identicalCharacters(char chars[], int idx) {
      int count = 0;
      int start = idx;
      while(idx < chars.length && chars[start] == chars[idx]) {
          count++;
          idx++;
      }
      return count;
      
  }

  int performOperations(int len, int reps , int k) {
    if(reps <= len) {
        return 0;
    }
    int l = 0; 
    int r = k;
    int ans = k + 1;
    while(l <= r) {
        int mid = (l + r) >> 1;
        if((reps/ (mid + 1)) <= len) {
            ans = mid;
            r = mid - 1;
        } else {
            l = mid + 1;
        }
    }
    return ans;
  }

    
   boolean alternatingString(char chars[], int ops) {
        return ops >= Math.min(countMissMatch(chars, 0), countMissMatch(chars, 1));
   }
    int countMissMatch(char chars[], int start) {
        int count = 0;
        for(char ch : chars) {
            if(start != (ch - '0')) {
                count++;
            }
            start = 1 - start;
        }
        return count;
    }
}
```

### 💡 Approach 2: Explained thoroughly || Binary Search on length || O(n.logn) || 2ms || 100 % beat runtime & memory — [`Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach2.java`](./Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach2.java)

#### 📝 Explanation

- Binary search on length (x), if array is capable to flip <= maxflip to make length (x) as maximum substring of identical item, then that length is possible to have as an answer, therefore now check for lengths lesser than current possible length (x) else check for lengths greater than current x.
- Main idea was that to flip identical items in such a way that the boundary where different item encounters (ex. 01 or 10) doesn't gets flip.
- Ex:- let x = 4 (which we checking for as possible answer)
let string = 000001111
two possible way to flip (Based on 0 indexing) :-
1.
    Step wise:
    000001111
    ...........1.........( fliped 4th item )
    000011111 (if we flip 4th index '0' -> '1')
    ....................0
    000011110 (as consecutive 5 '1' 's are there so last that means flip 4th '1')
    in 2 flips we were able to get 4 as maximum length of substring of identical item

2. Step wise:
    000001111
    .......1............ ( fliped 3rd item )
    000101111 (we flip 3rd index '0' -> '1')
    in 1 flip we were able to get 4 as maximum length of substring of identical item

**Conclusion :- If we have to get x as maximum length of substring in any binary search call then dont flip xth identical item instead flip (x-1) th identical item so that next consecutive identical item doesnt gets affected.**

`Last check for length 1 separately
bcz if length 1 as maximum identical substring possible then
array should be equal to either 01010... or 101010.... now simply check how many index item is different from original provided array with newly created array (is that either 101010.... or 010101...)
`
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n.logn)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/smallest-substring-with-identical-characters-ii/solutions/6173242/)_

```java
import java.util.*;

public class Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach2 {
    static public int minLength(String s, int numOps) {
        char[] arr = s.toCharArray();
        int n = arr.length, start = 2, end = n, mid = 0, ans = n;
        while (start <= end) {
            mid = start + (end - start) / 2;
            boolean can = can(mid, arr, numOps);
            if (can) {
                ans = mid;
                end = mid - 1;
            } else start = mid + 1;
        }
        if (ans == 2 && checkForOne(arr, numOps)) return 1;
        return ans;
    }

    static boolean checkForOne(char[] arr, int opr) {
        int n = arr.length;
        char[] temp1 = new char[n];
        for (int i = 0; i < n; i++) 
            temp1[i] = (i % 2 == 1) ? '0' : '1';
        int cuts = 0;
        for (int i = 0; i < n; i++) if (arr[i] != temp1[i]) cuts++;
        if (cuts <= opr) return true;
        for (int i = 0; i < n; i++)
           temp1[i] = (i % 2 == 0) ? '0' : '1';
        cuts = 0;
        for (int i = 0; i < n; i++) if (arr[i] != temp1[i])  cuts++;
        return cuts <= opr;
    }

    static boolean can(int mid, char[] arr, int k) {
        int cuts = 0, n = arr.length, i = 0;
        while (i < n) {
            char current = arr[i];
            int freq = 0;
            while (i < n && arr[i] == current && freq <= mid) {
                i++;
                freq++;
            }
            if (freq > mid) cuts++;
        }
        return cuts <= k;
    }
}
```

### 💡 Approach 3: JAVA Implementation | Accepted✅ | Beats 100% in Runtime & Memory 🔥 — [`Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3.java`](./Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem requires finding the minimum length of a substring after performing a number of operations. Each operation reduces the size of a group in the string, and we need to minimize the length of the substring such that the operations do not exceed a given number. The alternating pattern of the string plays a key role in determining the groups, which will allow us to effectively apply binary search to minimize the length.

**Approach**

1. First, we calculate two possible patterns for the string: alternating starting with "0" and alternating starting with "1".
2. We calculate the number of operations needed to make the string match both patterns (a1 and a2).
3. If the number of operations needed for either pattern is less than or equal to the allowed operations (numOps), we return 1 as it’s possible to achieve the transformation.
4. If not, we use binary search on the possible substring lengths. For each length m, we calculate how many operations are needed to reduce all groups to size m or less.
5. The binary search will allow us to find the smallest possible length where the required number of operations is within the allowed limit.

**Complexity**

- Time complexity:
    - The binary search runs in O(logn), and for each length, we check the groups, which takes linear time, O(n).

- Space complexity: O(n)
    - We store the groups in a list, which takes linear space in the worst case.

_Explanation source: [original post](https://leetcode.com/problems/smallest-substring-with-identical-characters-ii/solutions/6173139/)_

```java
import java.util.*;

public class Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3 {
    private int check(List<Integer> gp, int m) {
        int res = 0;
        for (int x : gp) {
            if (x <= m) continue;
            res += x / (m + 1);
        }
        return res;
    }

    public int minLength(String s, int numOps) {
        int n = s.length();
        int a1 = 0, a2 = 0;
        String ok = "01";
        List<Integer> gp = new ArrayList<>();
        char prev = s.charAt(0);
        int curr = 0;
        int ans = 0;

        // Calculate `a1`, `a2`, and `gp` groups
        for (int i = 0; i < n; i++) {
            a1 += (s.charAt(i) != ok.charAt(i % 2)) ? 1 : 0;
            a2 += (s.charAt(i) != ok.charAt((i % 2) ^ 1)) ? 1 : 0;
            if (prev != s.charAt(i)) {
                gp.add(curr);
                curr = 0;
            }
            curr++;
            ans = Math.max(ans, curr);
            prev = s.charAt(i);
        }
        gp.add(curr);

        // If either `a1` or `a2` is less than or equal to `numOps`, return 1
        if (a1 <= numOps || a2 <= numOps) {
            return 1;
        }

        // Binary search to find the minimum length
        int l = 2, r = ans;
        while (l <= r) {
            int m = (l + r) / 2;
            int bruh = check(gp, m);
            if (bruh <= numOps) {
                ans = m;
                r = m - 1;
            } else {
                l = m + 1;
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3399_smallest_substring_with_identical_characters_ii/java/Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach1Test.java)
- [`Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3399_smallest_substring_with_identical_characters_ii/java/Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach2Test.java)
- [`Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3399_smallest_substring_with_identical_characters_ii/java/Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
