<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3008 — Find Beautiful Indices in the Given Array II

### *Binary Search · Two Pointers, String, Binary Search, Rolling Hash, String Matching, Hash Function, Z Algorithm, Knuth–Morris–Pratt Algorithm, Boyer–Moore String-Search Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3008** | 🔴 Hard | Two Pointers, String, Binary Search, Rolling Hash, String Matching, Hash Function, Z Algorithm, Knuth–Morris–Pratt Algorithm, Boyer–Moore String-Search Algorithm | [`Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach1.java`](./Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach1.java) · [`Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach2.java`](./Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach2.java) · [`Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach3.java`](./Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-beautiful-indices-in-the-given-array-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `s`, a string `a`, a string `b`, and an integer `k`.

An index `i` is **beautiful** if:

  * `0 <= i <= s.length - a.length`
  * `s[i..(i + a.length - 1)] == a`
  * There exists an index `j` such that: 
    * `0 <= j <= s.length - b.length`
    * `s[j..(j + b.length - 1)] == b`
    * `|j - i| <= k`



Return _the array that contains beautiful indices in**sorted order from smallest to largest**_.

**Example 1:**
    
    
    **Input:** s = "isawsquirrelnearmysquirrelhouseohmy", a = "my", b = "squirrel", k = 15
    **Output:** [16,33]
    **Explanation:** There are 2 beautiful indices: [16,33].
    - The index 16 is beautiful as s[16..17] == "my" and there exists an index 4 with s[4..11] == "squirrel" and |16 - 4| <= 15.
    - The index 33 is beautiful as s[33..34] == "my" and there exists an index 18 with s[18..25] == "squirrel" and |33 - 18| <= 15.
    Thus we return [16,33] as the result.
    

**Example 2:**
    
    
    **Input:** s = "abcd", a = "a", b = "a", k = 4
    **Output:** [0]
    **Explanation:** There is 1 beautiful index: [0].
    - The index 0 is beautiful as s[0..0] == "a" and there exists an index 0 with s[0..0] == "a" and |0 - 0| <= 4.
    Thus we return [0] as the result.
    

**Constraints:**

  * `1 <= k <= s.length <= 5 * 10^5`
  * `1 <= a.length, b.length <= 5 * 10^5`
  * `s`, `a`, and `b` contain only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Kmp and BS solution — [`Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach1.java`](./Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach1.java)

#### 📝 Explanation

**Solution Explanation**

This solution solves a problem involving the search for indices in a string `s` where two patterns `a` and `b` are found within a certain range determined by the variable `k`. The goal is to identify all indices where `a` appears in `s` and check if `b` appears within the range `[it - k, it + k]` for each index `it` where `a` is found. The solution uses string matching and binary search to efficiently find the required indices.

**Overview of Key Methods**

**1. `beautifulIndices(String s, String a, String b, int k)`**

This is the main function that returns a list of indices in `s` where the pattern `a` appears and the pattern `b` appears within a range of `k`.

**Steps**

- **KMP Algorithm**: Compute the Longest Prefix-Suffix (LPS) array for both patterns `a` and `b` using the `kmp` method. This helps in efficient string matching.
- **Finding Indices**: Use the `findIndex` method to find all the occurrences of `a` and `b` in the string `s` based on their LPS arrays.
- **Range Check**: For each index where `a` occurs, check if `b` occurs within the range `[it - k, it + k]` using the `isPresent` method. If it does, add the index to the result list.

**Returns**

- A list of indices where both `a` and `b` meet the criteria.

**2. `kmp(String a)`**

This helper method computes the KMP (Knuth-Morris-Pratt) prefix array (also called the LPS array) for the pattern `a`. The LPS array is used to avoid redundant comparisons when finding occurrences of `a` in a string.

**Steps**

- The method iterates over the string `a` and builds the LPS array such that `lcs[i]` stores the length of the longest prefix which is also a suffix for the substring `a[0..i]`.

**Returns**

- The LPS array which is used for fast string matching.

**3. `findIndex(String s, String a, int[] lcs)`**

This helper method uses the KMP algorithm to find all starting indices in string `s` where the pattern `a` occurs.

**Steps**

- It iterates over the string `s` and uses the LPS array (`lcs`) to efficiently search for occurrences of `a` within `s`.
- Whenever a full match of `a` is found, the starting index of that match is added to the result list.

**Returns**

- A list of indices where `a` appears in string `s`.

**4. `isPresent(List<Integer> nums, int s, int e)`**

This method checks whether there is an index in the list `nums` that lies within the inclusive range `[s, e]`. The list `nums` is assumed to be sorted.

**Steps**

- It uses binary search to check if there is an index in `nums` that lies within the range `[s, e]`.
- Binary search is used for efficient querying of the sorted list.

**Returns**

- `true` if there is an index within the range, otherwise `false`.

---

**Detailed Workflow**

1. **KMP Preprocessing**: For each of the patterns `a` and `b`, the `kmp` method computes the LPS arrays. This preprocessing step ensures that the subsequent search operations can be performed efficiently.

2. **Index Finding**: The `findIndex` method is used to gather the indices where both `a` and `b` occur in the string `s`. These are stored in the lists `occa` and `occb`, respectively.

3. **Range Checking**: For each index `it` in `occa`, the `isPresent` method checks if any index in `occb` lies within the range `[it - k, it + k]`. If it does, `it` is added to the result list `ans`.

4. **Return the Result**: The method returns the list of indices where `a` and `b` meet the criteria.

---

**Example Walkthrough**

Consider the example with:
- `s = "ababcababc"`
- `a = "ab"`
- `b = "abc"`
- `k = 1`

1. **KMP Preprocessing**:
   - For `a = "ab"`, the LPS array might be `[0, 0]`.
   - For `b = "abc"`, the LPS array might be `[0, 0, 0]`.

2. **Finding Occurrences**:
   - The occurrences of `a = "ab"` in `s` are found at indices `[0, 2, 4, 6, 8]`.
   - The occurrences of `b = "abc"` in `s` are found at indices `[0, 4]`.

3. **Checking Range**:
   - For `it = 0` (from `a`), check if `b` occurs within `[0-1, 0+1] = [-1, 1]`. No valid index for `b`.
   - For `it = 2` (from `a`), check if `b` occurs within `[2-1, 2+1] = [1, 3]`. No valid index for `b`.
   - For `it = 4` (from `a`), check if `b` occurs within `[4-1, 4+1] = [3, 5]`. `b` is found at index `4`.
   - For `it = 6` (from `a`), check if `b` occurs within `[6-1, 6+1] = [5, 7]`. No valid index for `b`.
   - For `it = 8` (from `a`), check if `b` occurs within `[8-1, 8+1] = [7, 9]`. No valid index for `b`.

4. **Return the Result**: The result list contains the index `[4]`.

Thus, the output is `[4]`.

---

**Time Complexity Analysis**

- **KMP Preprocessing**: The KMP algorithm has a time complexity of O(n) where `n` is the length of the string `a` or `b`.
- **Finding Indices**: The `findIndex` method runs in O(m + n) where `m` is the length of string `s` and `n` is the length of the pattern `a` or `b`.
- **Binary Search**: The `isPresent` method runs in O(log p) where `p` is the number of occurrences of pattern `b` in `s`.

The overall time complexity is approximately O(m + n + p log p), where `m` is the length of `s`, `n` is the length of `a` or `b`, and `p` is the number of occurrences of `b` in `s`.

_Explanation source: [original post](https://leetcode.com/problems/find-beautiful-indices-in-the-given-array-ii/solutions/6270384/)_

```java
import java.util.*;

public class Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach1 {
    public List<Integer> beautifulIndices(String s, String a, String b, int k) {
        int[] lcsa = kmp(a);
        int[] lcsb = kmp(b);

        List<Integer> occa = findIndex(s,a,lcsa);
        List<Integer> occb = findIndex(s,b,lcsb);
        
        List<Integer> ans = new ArrayList<>();

        for(int it : occa){
            if(isPresent(occb, it-k, it+k)){
                ans.add(it);
            }
        }

        return ans;
    }

    private int[] kmp(String a){
        int[] lcs = new int[a.length()];

        for(int i = 1, j = 0;i < a.length();i++){
            while (j > 0 && a.charAt(i) != a.charAt(j)) {
                j = lcs[j - 1];
            }
            
            if (a.charAt(i) == a.charAt(j)) {
                j++;
            }
            
            lcs[i] = j;
        }

        return lcs;
    }

    private List<Integer> findIndex(String s, String a, int[] lcs){
        List<Integer> index = new ArrayList<>();

        for(int i = 0, j = 0;i < s.length();i++){
            while(j > 0 && s.charAt(i) != a.charAt(j)){
                j = lcs[j-1];
            }

            if(s.charAt(i) == a.charAt(j)){
                j++;
            }

            if(j == a.length()){
                index.add(i-j+1);
                j = lcs[j-1];
            }
        }

        return index;
    }

    private boolean isPresent(List<Integer> nums, int s, int e){
        int lo = 0, hi = nums.size()-1;

        while(lo <= hi){
            int mid = (lo + hi) / 2;

            if(nums.get(mid) < s){
                lo = mid + 1;
            }
            else if(nums.get(mid) > e){
                hi = mid - 1;
            }
            else{
                return true;
            }
        }

        return false;
    }
}
```

### 💡 Approach 2: z function O(n) in java — [`Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach2.java`](./Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach2.java)

#### 📝 Explanation

A **z function** implementation to find repeated patterns

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(s+max(a,b))
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-beautiful-indices-in-the-given-array-ii/solutions/8575279/)_

```java
import java.util.*;

public class Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach2 {
    int A = 29, B = (int)1e9+9;
    public List<Integer> beautifulIndices(String s, String a, String b, int k) {
        if(a.length()>s.length() || b.length()>s.length())return new ArrayList<>();

        int n = s.length();
        int na = a.length(), nb = b.length();
        a = a + "#" + s;
        b = b + "#" + s;
        int[] z = new int[a.length()]; zfunc(a, z);
        int[] z1 = new int[b.length()]; zfunc(b, z1);

        List<Integer> indxA = new ArrayList<>();helper(z, indxA, na);
        List<Integer> indxB = new ArrayList<>();helper(z1, indxB, nb);
        
        List<Integer> out = new ArrayList<>();
        int j = 0;
        for (int i : indxA) {
            while (j < indxB.size() && indxB.get(j) < i - k) {
                j++;
            }
            if (j < indxB.size() && indxB.get(j) <= i + k) {
                out.add(i);
            }
        }
        return out;
    }
    private void zfunc(String s, int[] z){
        int l=0,r=0, n = z.length;
        for(int i=1;i<n;i++){
            z[i] = Math.max(0, Math.min(z[i-l], r-i));
            while(i+z[i]<n && s.charAt(z[i]) == s.charAt(i+z[i]))z[i]++;
            if(i+z[i]>r){
                l = i;
                r = i+z[i];
            }
        }
    }
    private void helper(int[] z, List<Integer> save, int len){
        for(int i=0;i+len+1<z.length;i++){
            if(z[i+len+1]==len)save.add(i);
        }
    }
}
```

### 💡 Approach 3: Rabin Karp in Java — [`Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach3.java`](./Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach3.java)

#### 📝 Explanation

Very cumbersome problem
We can also use A = 29 for this btw.

**Complexity**

- Time complexity: O(n + ∣indxA∣+∣indxB∣)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-beautiful-indices-in-the-given-array-ii/solutions/8572903/)_

```java
import java.util.*;

public class Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach3 {
    int A = 31, B = (int)1e9+9;
    public List<Integer> beautifulIndices(String s, String a, String b, int k) {
        if(a.length()>s.length() || b.length()>s.length())return new ArrayList<>();

        int n = s.length();
        int[] hpref = new int[n+1];
        long[] pow = new long[n];
        pow[0] = 1;
        for(int i=1;i<n;i++)pow[i] = (pow[i-1]*A)%B;
        for(int i=0;i<n;i++)hpref[i+1] = (int)((hpref[i] + (s.charAt(i)-'a'+1l)*pow[i])%B);
        
        long hashA = 0, hashB = 0;
        for(int i=0;i<a.length();i++)hashA = (int)((hashA + (a.charAt(i)-'a'+1l)*pow[i])%B);
        for(int i=0;i<b.length();i++)hashB = (int)((hashB + (b.charAt(i)-'a'+1l)*pow[i])%B);
        List<Integer> indxA = new ArrayList<>();helper(hpref, pow, hashA, indxA, a.length());
        List<Integer> indxB = new ArrayList<>();helper(hpref, pow, hashB, indxB, b.length());
        
        List<Integer> out = new ArrayList<>();
        int j = 0;
        for (int i : indxA) {
            while (j < indxB.size() && indxB.get(j) < i - k) {
                j++;
            }
            if (j < indxB.size() && indxB.get(j) <= i + k) {
                out.add(i);
            }
        }
        return out;
    }
    private void helper(int[] hpref, long[] pow, long hpat, List<Integer> save, int len){
        for(int i=0;i+len<hpref.length;i++){
            long hash = (hpref[i+len] + B - hpref[i]) % B;
            if(hash == (hpat*pow[i])%B)save.add(i);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3008_find_beautiful_indices_in_the_given_array_ii/java/Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach1Test.java)
- [`Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3008_find_beautiful_indices_in_the_given_array_ii/java/Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach2Test.java)
- [`Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3008_find_beautiful_indices_in_the_given_array_ii/java/Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
