[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1616 — Split Two Strings to Make Palindrome (Python)

## 📖 Problem Statement

You are given two strings `a` and `b` of the same length. Choose an index and split both strings **at the same index** , splitting `a` into two strings: `a_prefix` and `a_suffix` where `a = a_prefix + a_suffix`, and splitting `b` into two strings: `b_prefix` and `b_suffix` where `b = b_prefix + b_suffix`. Check if `a_prefix + b_suffix` or `b_prefix + a_suffix` forms a palindrome.

When you split a string `s` into `s_prefix` and `s_suffix`, either `s_suffix` or `s_prefix` is allowed to be empty. For example, if `s = "abc"`, then `"" + "abc"`, `"a" + "bc"`, `"ab" + "c"` , and `"abc" + ""` are valid splits.

Return `true` _if it is possible to form_ _a palindrome string, otherwise return_`false`.

**Notice** that `x + y` denotes the concatenation of strings `x` and `y`.

**Example 1:**
    
    
    **Input:** a = "x", b = "y"
    **Output:** true
    **Explaination:** If either a or b are palindromes the answer is true since you can split in the following way:
    a_prefix = "", a_suffix = "x"
    b_prefix = "", b_suffix = "y"
    Then, a_prefix + b_suffix = "" + "y" = "y", which is a palindrome.
    

**Example 2:**
    
    
    **Input:** a = "xbdef", b = "xecab"
    **Output:** false
    

**Example 3:**
    
    
    **Input:** a = "ulacfd", b = "jizalu"
    **Output:** true
    **Explaination:** Split them at index 3:
    a_prefix = "ula", a_suffix = "cfd"
    b_prefix = "jiz", b_suffix = "alu"
    Then, a_prefix + b_suffix = "ula" + "alu" = "ulaalu", which is a palindrome.
    

**Constraints:**

  * `1 <= a.length, b.length <= 10^5`
  * `a.length == b.length`
  * `a` and `b` consist of lowercase English letters

---

## 🐍 Python Solutions

**Python tests:** [`Solution1616_SplitTwoStringsToMakePalindrome_test.py`](../../../../../../test/python/two_pointers/lc_1616_split_two_strings_to_make_palindrome/Solution1616_SplitTwoStringsToMakePalindrome_test.py)

### 🐍 Python 1: 思路记录 — [`Solution1616_SplitTwoStringsToMakePalindrome.py`](./Solution1616_SplitTwoStringsToMakePalindrome.py)

#### 📝 Explanation

**Intuition**

有点难想
就是一个一个枚举是可以的，但是会超时
所以用双指针
如果左和右相等，说明是回文
那么就代表不用检查他两
l += 1
r -= 1
退出来的时候中间的才是需要被检查的，因为左右都是回文的嘛
所以无论a中间回文（a中0到l-1和b的r到n-1回文，中间也回文 拼起来也回文）
或者b中间回文(a到中间和b从最后一个到r都是回文的，l到r也是回文，那么拼起来也是回文)
代表就是满足要求的
反之再交换带入一下就可以又得到b prefix和a suffix

_Explanation source: [original post](https://leetcode.com/problems/split-two-strings-to-make-palindrome/solutions/6376395/)_

```python
class Solution1616_SplitTwoStringsToMakePalindrome:
    def checkPalindromeFormation(self, a: str, b: str) -> bool:
        def check(a:str, b:str) -> bool:
            n = len(a)
            l = 0
            r = n - 1
            while l < r and a[l] == b[r]:
                l += 1
                r -= 1
            t = a[l:r+1]
            p = b[l:r+1]
            return t == t[::-1] or p == p[::-1]
        return check(a,b) or check(b,a)
```
