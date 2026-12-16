[← Back to Strings](../../README.md)

# 🧩 #1807 — Evaluate the Bracket Pairs of a String (Python)

## 📖 Problem Statement

You are given a string `s` that contains some bracket pairs, with each pair containing a **non-empty** key.

  * For example, in the string `"(name)is(age)yearsold"`, there are **two** bracket pairs that contain the keys `"name"` and `"age"`.



You know the values of a wide range of keys. This is represented by a 2D string array `knowledge` where each `knowledge[i] = [key_i, value_i]` indicates that key `key_i` has a value of `value_i`.

You are tasked to evaluate **all** of the bracket pairs. When you evaluate a bracket pair that contains some key `key_i`, you will:

  * Replace `key_i` and the bracket pair with the key's corresponding `value_i`.
  * If you do not know the value of the key, you will replace `key_i` and the bracket pair with a question mark `"?"` (without the quotation marks).



Each key will appear at most once in your `knowledge`. There will not be any nested brackets in `s`.

Return _the resulting string after evaluating**all** of the bracket pairs._

**Example 1:**
    
    
    **Input:** s = "(name)is(age)yearsold", knowledge = [["name","bob"],["age","two"]]
    **Output:** "bobistwoyearsold"
    **Explanation:**
    The key "name" has a value of "bob", so replace "(name)" with "bob".
    The key "age" has a value of "two", so replace "(age)" with "two".
    

**Example 2:**
    
    
    **Input:** s = "hi(name)", knowledge = [["a","b"]]
    **Output:** "hi?"
    **Explanation:** As you do not know the value of the key "name", replace "(name)" with "?".
    

**Example 3:**
    
    
    **Input:** s = "(a)(a)(a)aaa", knowledge = [["a","yes"]]
    **Output:** "yesyesyesaaa"
    **Explanation:** The same key can appear multiple times.
    The key "a" has a value of "yes", so replace all occurrences of "(a)" with "yes".
    Notice that the "a"s not in a bracket pair are not evaluated.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `0 <= knowledge.length <= 10^5`
  * `knowledge[i].length == 2`
  * `1 <= key_i.length, value_i.length <= 10`
  * `s` consists of lowercase English letters and round brackets `'('` and `')'`.
  * Every open bracket `'('` in `s` will have a corresponding close bracket `')'`.
  * The key in each bracket pair of `s` will be non-empty.
  * There will not be any nested bracket pairs in `s`.
  * `key_i` and `value_i` consist of lowercase English letters.
  * Each `key_i` in `knowledge` is unique.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1807_EvaluateTheBracketPairsOfAString_Approach1_test.py`](../../../../../../test/python/strings/lc_1807_evaluate_the_bracket_pairs_of_a_string/Solution1807_EvaluateTheBracketPairsOfAString_Approach1_test.py) · [`Solution1807_EvaluateTheBracketPairsOfAString_Approach2_test.py`](../../../../../../test/python/strings/lc_1807_evaluate_the_bracket_pairs_of_a_string/Solution1807_EvaluateTheBracketPairsOfAString_Approach2_test.py) · [`Solution1807_EvaluateTheBracketPairsOfAString_Approach3_test.py`](../../../../../../test/python/strings/lc_1807_evaluate_the_bracket_pairs_of_a_string/Solution1807_EvaluateTheBracketPairsOfAString_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1807_EvaluateTheBracketPairsOfAString_Approach1.py`](./Solution1807_EvaluateTheBracketPairsOfAString_Approach1.py)

```python
class Solution1807_EvaluateTheBracketPairsOfAString_Approach1:
    def evaluate(self, s: str, knowledge: List[List[str]]) -> str:
        d = dict(knowledge)
        ans, start = [], -1
        for i, c in enumerate(s):
            if c == "(":
                start = i
            elif c == ")":
                ans.append(d.get(s[start + 1 : i], "?"))
                start = -1
            elif start < 0:
                ans.append(c)
        return "".join(ans)
```

### 🐍 Python 2: Evaluate Bracket Pairs | Hash Table + String Parsing | Regex | Beats 100% — [`Solution1807_EvaluateTheBracketPairsOfAString_Approach2.py`](./Solution1807_EvaluateTheBracketPairsOfAString_Approach2.py)

#### 📝 Explanation

**Intuition**

First, we establish a $dictionary$ from $knowledge$ using a $Hash~Table$, where each $key$ maps to its corresponding $value$.

Each bracket pair contains exactly one $key$, so evaluating the string reduces to two simple $operations$:

* $\textbf{Outside~brackets}:$ keep the character unchanged.
* $\textbf{Inside~brackets}:$ replace the $key$ with its $value$.
{:align=center}

Since $bracket~pairs$ are not nested, the key extraction becomes very straightforward.

---

**String Parsing**

We take advantage of the predictable structure of the $input~string$.
 Thus, at each $index$ $i$, we only check whether the current $char$ is $“(”$ or not.

- If we encounter $“(”$, we find the $index$ of its corresponding $“)”$ and extract the $substring$ between them as the $key$.
- Otherwise, $char$ is outside a bracket pair, so we copy it directly to the output string $res$.

{:align=center}

* We use the extracted $key$ to check the $dictionary$:

  * If the $key$ exists, we copy its corresponding $value$ to the $output$ string $res$.
  * If not found, we instead copy $“?”$.
  * The closing bracket marks the end of the pair, so we move the current $index$ to its position, and continue the process until we parse the entire string.

Finally, we $return$ the output string.

---

**Regular Expressions**

Same as the previous approach, but we also utilize a $regex\ pattern$ to match each bracket pair:

- $“\backslash(”$ matches the opening bracket $“(”$.
- $“([^\wedge)]+)”$ captures the characters between the brackets.
- $“\backslash)”$ matches the closing bracket $“)”$.

**Time Complexity:** $O(N+K)$
**Space Complexity:** $O(N+K)$

_Explanation source: [original post](https://leetcode.com/problems/evaluate-the-bracket-pairs-of-a-string/solutions/8540227/)_

```python
class Solution1807_EvaluateTheBracketPairsOfAString_Approach2:

    def evaluate(self, s: str, knowledge: List[List[str]]) -> str:

        d = dict(knowledge)

        return re.sub(r"\((\w+)\)", lambda m: d.get(m[1], "?"), s)
```

### 🐍 Python 3: God is Great 475 — [`Solution1807_EvaluateTheBracketPairsOfAString_Approach3.py`](./Solution1807_EvaluateTheBracketPairsOfAString_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/evaluate-the-bracket-pairs-of-a-string/solutions/8540582/)_

```python
class Solution1807_EvaluateTheBracketPairsOfAString_Approach3:
    def evaluate(self, s: str, knowledge: list[list[str]]) -> str:
        mp = {k: v for k, v in knowledge}
        ans = []
        i = 0
        while i < len(s):
            if s[i] == '(':
                i += 1
                key = []
                while s[i] != ')':
                    key.append(s[i])
                    i += 1
                i += 1
                ans.append(mp.get("".join(key), "?"))
            else:
                ans.append(s[i])
                i += 1
        return "".join(ans)
```
