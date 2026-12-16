[← Back to Strings](../../README.md)

# 🧩 #854 — K-Similar Strings (Python)

## 📖 Problem Statement

Strings `s1` and `s2` are `k`**-similar** (for some non-negative integer `k`) if we can swap the positions of two letters in `s1` exactly `k` times so that the resulting string equals `s2`.

Given two anagrams `s1` and `s2`, return the smallest `k` for which `s1` and `s2` are `k`**-similar**.

**Example 1:**
    
    
    **Input:** s1 = "ab", s2 = "ba"
    **Output:** 1
    **Explanation:** The two string are 1-similar because we can use one swap to change s1 to s2: "ab" --> "ba".
    

**Example 2:**
    
    
    **Input:** s1 = "abc", s2 = "bca"
    **Output:** 2
    **Explanation:** The two strings are 2-similar because we can use two swaps to change s1 to s2: "abc" --> "bac" --> "bca".
    

**Constraints:**

  * `1 <= s1.length <= 20`
  * `s2.length == s1.length`
  * `s1` and `s2` contain only lowercase letters from the set `{'a', 'b', 'c', 'd', 'e', 'f'}`.
  * `s2` is an anagram of `s1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0854_KSimilarStrings_test.py`](../../../../../../test/python/strings/lc_0854_k_similar_strings/Solution0854_KSimilarStrings_test.py)

### 🐍 Python 1: K-Similar Strings — BFS & State Transformation Optimization for Minimum Swaps. — [`Solution0854_KSimilarStrings.py`](./Solution0854_KSimilarStrings.py)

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

_Explanation source: [original post](https://leetcode.com/problems/k-similar-strings/solutions/7736652/)_

```python
class Solution0854_KSimilarStrings:
    def kSimilarity(self, s1: str, s2: str) -> int:
        #the deque keeps track of the set of strings that we want to perform swaps on
        #at the start, the deque contains only s1
        deque = collections.deque([s1])

        #this set wasn't mentioned in the "intuition" part. it helps us avoid doing repeated work by adding the same strings to our deque
        seen = set() 

        answ=0 #counter for the number of "swaps" done so far


        while deque:
            for _ in range(len(deque)): #loops through each string in the deque

                string = deque.popleft() #gets the first string in the deque
                if string ==s2: return answ

                #finds the first non-matching letter in s1
                #this satisfies condition 1 of a "useful" swap
                #ex: this would be s1[3] in the above example
                i=0
                while string[i]==s2[i]:
                    i+=1

                #checks all the other letters for potential swaps
                for j in range(i+1, len(string)):
                    if string[i]==s2[j]!=s1[j]: #checks conditions 2 and 3 of a useful swap

                        #swaps the letters at positions i and j
                        new = string[:i] + string[j] + string[i+1:j] + string[i] + string[j+1:]

                        #adds the "new string" if it was not previously added
                        if new not in seen:
                            seen.add(new)
                            deque.append(new)

            #record that one more swap was done for each string in the deque
            answ+=1
```
