<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #770 — Basic Calculator IV

### *Stacks & Queues · Hash Table, Math, String, Stack, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#770** | 🔴 Hard | Hash Table, Math, String, Stack, Recursion | [`Solution0770_BasicCalculatorIv_Approach1.java`](./Solution0770_BasicCalculatorIv_Approach1.java) · [`Solution0770_BasicCalculatorIv_Approach2.java`](./Solution0770_BasicCalculatorIv_Approach2.java) · [`Solution0770_BasicCalculatorIv_Approach3.java`](./Solution0770_BasicCalculatorIv_Approach3.java) | [Open Problem](https://leetcode.com/problems/basic-calculator-iv/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an expression such as `expression = "e + 8 - a + 5"` and an evaluation map such as `{"e": 1}` (given in terms of `evalvars = ["e"]` and `evalints = [1]`), return a list of tokens representing the simplified expression, such as `["-1*a","14"]`

  * An expression alternates chunks and symbols, with a space separating each chunk and symbol.
  * A chunk is either an expression in parentheses, a variable, or a non-negative integer.
  * A variable is a string of lowercase letters (not including digits.) Note that variables can be multiple letters, and note that variables never have a leading coefficient or unary operator like `"2x"` or `"-x"`.



Expressions are evaluated in the usual order: brackets first, then multiplication, then addition and subtraction.

  * For example, `expression = "1 + 2 * 3"` has an answer of `["7"]`.



The format of the output is as follows:

  * For each term of free variables with a non-zero coefficient, we write the free variables within a term in sorted order lexicographically. 
    * For example, we would never write a term like `"b*a*c"`, only `"a*b*c"`.
  * Terms have degrees equal to the number of free variables being multiplied, counting multiplicity. We write the largest degree terms of our answer first, breaking ties by lexicographic order ignoring the leading coefficient of the term. 
    * For example, `"a*a*b*c"` has degree `4`.
  * The leading coefficient of the term is placed directly to the left with an asterisk separating it from the variables (if they exist.) A leading coefficient of 1 is still printed.
  * An example of a well-formatted answer is `["-2*a*a*a", "3*a*a*b", "3*b*b", "4*a", "5*c", "-6"]`.
  * Terms (including constant terms) with coefficient `0` are not included. 
    * For example, an expression of `"0"` has an output of `[]`.



**Note:** You may assume that the given expression is always valid. All intermediate results will be in the range of `[-2^31, 2^31 - 1]`.

**Example 1:**
    
    
    **Input:** expression = "e + 8 - a + 5", evalvars = ["e"], evalints = [1]
    **Output:** ["-1*a","14"]
    

**Example 2:**
    
    
    **Input:** expression = "e - 8 + temperature - pressure", evalvars = ["e", "temperature"], evalints = [1, 12]
    **Output:** ["-1*pressure","5"]
    

**Example 3:**
    
    
    **Input:** expression = "(e + 8) * (e - 8)", evalvars = [], evalints = []
    **Output:** ["1*e*e","-64"]
    

**Constraints:**

  * `1 <= expression.length <= 250`
  * `expression` consists of lowercase English letters, digits, `'+'`, `'-'`, `'*'`, `'('`, `')'`, `' '`.
  * `expression` does not contain any leading or trailing spaces.
  * All the tokens in `expression` are separated by a single space.
  * `0 <= evalvars.length <= 100`
  * `1 <= evalvars[i].length <= 20`
  * `evalvars[i]` consists of lowercase English letters.
  * `evalints.length == evalvars.length`
  * `-100 <= evalints[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Symbolic Expression Evaluation with Variable Substitution (LeetCode 770) — [`Solution0770_BasicCalculatorIv_Approach1.java`](./Solution0770_BasicCalculatorIv_Approach1.java)

#### 📝 Explanation

**Intuition**

Treat each algebraic term as `(coefficient, sorted list of variables)`. Use a map/dictionary keyed by the sorted list of variables to combine like terms. Parse the expression using tokenization + stack-based (shunting-yard style) evaluation honoring parentheses and operator precedence (`*` > `+`/`-`). Substitute known variable values into constants before simplifying.

---

**Approach**

1. Tokenize the expression into numbers, variable names, operators and parentheses.
2. Use two stacks: `vals` (polynomial maps) and `ops` (operators).
3. When encountering a token:

   * If a number → create a constant polynomial `{(): value}`.
   * If a variable:

     * If in evalmap → substitute to constant `{(): value}`.
     * Else → single-variable term `{(var,): 1}`.
   * If operator/parenthesis → handle precedence and stack operations.
4. Implement `add`, `sub`, `mul` operating on polynomial maps.
5. After full evaluation, sort terms by degree descending and lexicographically, format output strings.

---

**Complexity**

* **Time complexity:** Worst-case `O(n * t^2)` where `n` = tokens and `t` = number of distinct terms (multiplications can cause blow-up). Sorting final terms costs `O(t log t)`.
* **Space complexity:** `O(t)` to store polynomial terms.

---

**Programming Languages**

---

**Result**

* Correctly parses and evaluates algebraic expressions with variables, integers, parentheses, addition, subtraction, and multiplication.
* Substitutes given variables with their corresponding integer values before simplification.
* Outputs the fully simplified polynomial as a list of terms sorted by degree (descending) and lexicographically for equal degrees.

---

_Explanation source: [original post](https://leetcode.com/problems/basic-calculator-iv/solutions/7060378/)_

```java
import java.util.*;

public class Solution0770_BasicCalculatorIv_Approach1 {
    public List<String> basicCalculatorIV(String expression, String[] evalvars, int[] evalints) {
        Map<String, Integer> evalmap = new HashMap<>();
        for (int i = 0; i < evalvars.length; i++) evalmap.put(evalvars[i], evalints[i]);

        List<String> tokens = tokenize(expression);
        Map<List<String>, Integer> poly = parseExpression(tokens, evalmap);

        List<Map.Entry<List<String>, Integer>> list = new ArrayList<>(poly.entrySet());
        list.sort((a, b) -> {
            if (b.getKey().size() != a.getKey().size()) return b.getKey().size() - a.getKey().size();
            // lexicographic compare by joining with '*'
            return String.join("*", a.getKey()).compareTo(String.join("*", b.getKey()));
        });

        List<String> ans = new ArrayList<>();
        for (var e : list) {
            int coeff = e.getValue();
            if (coeff == 0) continue;
            StringBuilder sb = new StringBuilder();
            sb.append(coeff);
            for (String v : e.getKey()) sb.append("*").append(v);
            ans.add(sb.toString());
        }
        return ans;
    }

    private List<String> tokenize(String expr) {
        List<String> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for (char c : expr.toCharArray()) {
            if (Character.isLetterOrDigit(c)) sb.append(c);
            else {
                if (sb.length() > 0) { tokens.add(sb.toString()); sb.setLength(0); }
                if (c == '+' || c == '-' || c == '*' || c == '(' || c == ')') tokens.add(String.valueOf(c));
            }
        }
        if (sb.length() > 0) tokens.add(sb.toString());
        return tokens;
    }

    private Map<List<String>, Integer> parseExpression(List<String> tokens, Map<String, Integer> evalmap) {
        Deque<Map<List<String>, Integer>> vals = new ArrayDeque<>();
        Deque<String> ops = new ArrayDeque<>();
        Map<String, Integer> prec = Map.of("+",1, "-",1, "*",2);

        for (String tok : tokens) {
            if (tok.equals("(")) ops.push(tok);
            else if (tok.equals(")")) {
                while (!ops.peek().equals("(")) applyOp(vals, ops.pop());
                ops.pop();
            } else if (prec.containsKey(tok)) {
                while (!ops.isEmpty() && prec.containsKey(ops.peek()) && prec.get(ops.peek()) >= prec.get(tok)) {
                    applyOp(vals, ops.pop());
                }
                ops.push(tok);
            } else {
                vals.push(parseToken(tok, evalmap));
            }
        }
        while (!ops.isEmpty()) applyOp(vals, ops.pop());
        return vals.isEmpty() ? new HashMap<>() : vals.pop();
    }

    private void applyOp(Deque<Map<List<String>, Integer>> vals, String op) {
        Map<List<String>, Integer> b = vals.pop();
        Map<List<String>, Integer> a = vals.pop();
        if (op.equals("+")) vals.push(add(a, b));
        else if (op.equals("-")) vals.push(sub(a, b));
        else vals.push(mul(a, b));
    }

    private Map<List<String>, Integer> parseToken(String tok, Map<String, Integer> evalmap) {
        Map<List<String>, Integer> res = new HashMap<>();
        if (tok.matches("-?\\d+")) {
            res.put(Collections.emptyList(), Integer.parseInt(tok));
        } else if (evalmap.containsKey(tok)) {
            res.put(Collections.emptyList(), evalmap.get(tok));
        } else {
            res.put(Arrays.asList(tok), 1);
        }
        return res;
    }

    private Map<List<String>, Integer> combine(Map<List<String>, Integer> m) {
        Map<List<String>, Integer> res = new HashMap<>();
        for (var e : m.entrySet()) {
            if (e.getValue() != 0) res.put(e.getKey(), res.getOrDefault(e.getKey(), 0) + e.getValue());
        }
        res.entrySet().removeIf(kv -> kv.getValue() == 0);
        return res;
    }

    private Map<List<String>, Integer> add(Map<List<String>, Integer> a, Map<List<String>, Integer> b) {
        Map<List<String>, Integer> res = new HashMap<>(a);
        for (var e : b.entrySet()) res.put(e.getKey(), res.getOrDefault(e.getKey(), 0) + e.getValue());
        return combine(res);
    }

    private Map<List<String>, Integer> sub(Map<List<String>, Integer> a, Map<List<String>, Integer> b) {
        Map<List<String>, Integer> res = new HashMap<>(a);
        for (var e : b.entrySet()) res.put(e.getKey(), res.getOrDefault(e.getKey(), 0) - e.getValue());
        return combine(res);
    }

    private Map<List<String>, Integer> mul(Map<List<String>, Integer> a, Map<List<String>, Integer> b) {
        Map<List<String>, Integer> res = new HashMap<>();
        for (var ea : a.entrySet()) {
            for (var eb : b.entrySet()) {
                List<String> merged = new ArrayList<>(ea.getKey());
                merged.addAll(eb.getKey());
                Collections.sort(merged);
                res.put(merged, res.getOrDefault(merged, 0) + ea.getValue() * eb.getValue());
            }
        }
        return combine(res);
    }
}
```

### 💡 Approach 2: JAVA CODE — [`Solution0770_BasicCalculatorIv_Approach2.java`](./Solution0770_BasicCalculatorIv_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/basic-calculator-iv/solutions/7431594/)_

```java
import java.util.*;

public class Solution0770_BasicCalculatorIv_Approach2 {

    // Polynomial class
    class Poly {
        Map<String, Integer> map = new HashMap<>();

        Poly() {}

        Poly(int val) {
            if (val != 0) map.put("", val);
        }

        Poly(String var) {
            map.put(var, 1);
        }

        Poly add(Poly other) {
            Poly res = new Poly();
            res.map.putAll(this.map);
            for (String k : other.map.keySet()) {
                res.map.put(k, res.map.getOrDefault(k, 0) + other.map.get(k));
            }
            return res;
        }

        Poly sub(Poly other) {
            Poly res = new Poly();
            res.map.putAll(this.map);
            for (String k : other.map.keySet()) {
                res.map.put(k, res.map.getOrDefault(k, 0) - other.map.get(k));
            }
            return res;
        }

        Poly mul(Poly other) {
            Poly res = new Poly();
            for (String k1 : this.map.keySet()) {
                for (String k2 : other.map.keySet()) {
                    String key = merge(k1, k2);
                    res.map.put(key,
                        res.map.getOrDefault(key, 0) + this.map.get(k1) * other.map.get(k2));
                }
            }
            return res;
        }

        String merge(String a, String b) {
            if (a.isEmpty()) return b;
            if (b.isEmpty()) return a;
            List<String> vars = new ArrayList<>();
            vars.addAll(Arrays.asList(a.split("\\*")));
            vars.addAll(Arrays.asList(b.split("\\*")));
            Collections.sort(vars);
            return String.join("*", vars);
        }
    }

    public List<String> basicCalculatorIV(String expression, String[] evalvars, int[] evalints) {
        Map<String, Integer> eval = new HashMap<>();
        for (int i = 0; i < evalvars.length; i++) {
            eval.put(evalvars[i], evalints[i]);
        }

        Poly poly = parse(expression, eval);

        List<String> result = new ArrayList<>();
        List<String> keys = new ArrayList<>(poly.map.keySet());

        keys.sort((a, b) -> {
            int da = a.isEmpty() ? 0 : a.split("\\*").length;
            int db = b.isEmpty() ? 0 : b.split("\\*").length;
            if (da != db) return db - da;
            return a.compareTo(b);
        });

        for (String k : keys) {
            int coef = poly.map.get(k);
            if (coef == 0) continue;
            if (k.isEmpty()) {
                result.add(String.valueOf(coef));
            } else {
                result.add(coef + "*" + k);
            }
        }
        return result;
    }

    private Poly parse(String expr, Map<String, Integer> eval) {
        Stack<Poly> vals = new Stack<>();
        Stack<Character> ops = new Stack<>();

        for (int i = 0; i < expr.length(); ) {
            char c = expr.charAt(i);
            if (c == ' ') {
                i++;
            } else if (c == '(') {
                ops.push(c);
                i++;
            } else if (c == ')') {
                while (ops.peek() != '(') evalOp(vals, ops.pop());
                ops.pop();
                i++;
            } else if (c == '+' || c == '-' || c == '*') {
                while (!ops.isEmpty() && precedence(ops.peek()) >= precedence(c)) {
                    evalOp(vals, ops.pop());
                }
                ops.push(c);
                i++;
            } else {
                int j = i;
                while (j < expr.length() && expr.charAt(j) != ' ' &&
                       expr.charAt(j) != '+' && expr.charAt(j) != '-' &&
                       expr.charAt(j) != '*' && expr.charAt(j) != '(' &&
                       expr.charAt(j) != ')') j++;

                String token = expr.substring(i, j);
                Poly p;
                if (Character.isDigit(token.charAt(0))) {
                    p = new Poly(Integer.parseInt(token));
                } else if (eval.containsKey(token)) {
                    p = new Poly(eval.get(token));
                } else {
                    p = new Poly(token);
                }
                vals.push(p);
                i = j;
            }
        }

        while (!ops.isEmpty()) evalOp(vals, ops.pop());
        return vals.pop();
    }

    private void evalOp(Stack<Poly> vals, char op) {
        Poly b = vals.pop();
        Poly a = vals.pop();
        if (op == '+') vals.push(a.add(b));
        else if (op == '-') vals.push(a.sub(b));
        else vals.push(a.mul(b));
    }

    private int precedence(char op) {
        if (op == '*' ) return 2;
        if (op == '+' || op == '-') return 1;
        return 0;
    }
}
```

### 💡 Approach 3: Java Solution, Straight forward, On top of other Basic Calculator questions.  — [`Solution0770_BasicCalculatorIv_Approach3.java`](./Solution0770_BasicCalculatorIv_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It does not like the traditional calculator question. Now we have expression. Which means for each expression, it will consist by
1. pure digits - number, like `876`
2. coeffect + variables, like `-12abc`
3. The combination of 2 above, like `123 - 2*abd + 6*edf`

My code is definetly can be optimized. But I am lazy. The question is not friendly to Strongly Typed Programming Language.
**Approach**

<!-- Describe your approach to solving the problem. -->
Similar to basic calculator, instead of storing Integer, I store List of String to represent an expression.

Then each time, we need to calculate with its previous expression
like : `(a + b) * (c + d) = ab + ac + bc + bd`
Then store the result back to expression.

For the coeffects, like `-12abc`, I store it like `-1 * 12 * abc`
And use TreeMap to sort the key.

_Explanation source: [original post](https://leetcode.com/problems/basic-calculator-iv/solutions/6179328/)_

```java
import java.util.*;

public class Solution0770_BasicCalculatorIv_Approach3 {
    int i = 0;
    public List<String> basicCalculatorIV(String expression, String[] evalvars, int[] evalints) {
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < evalvars.length; i++) {
            map.put(evalvars[i], evalints[i]);
        }
        List<String> temp =  helper (expression, map);
        return compress(temp);
    }

    List<String> helper (String exp, Map<String, Integer> map) {
        Stack<List<String>> stack = new Stack<>();
        StringBuilder sb = new StringBuilder();
        List<String> tempExpression = new ArrayList<>();
        Integer number = null; // for corner case a number is 0 
        char sign = '+';
        while (i < exp.length()) {
            char c = exp.charAt(i++);
            if (c == ' ') {
                continue;
            }
            if (Character.isDigit(c)) { 
                number = number == null ? 0 : number;
                number = number * 10 + (c - '0');
            }
            if (Character.isLetter(c)) {
                sb.append(c);
            }
            if (c == '(') {
                tempExpression = helper (exp, map);
            } 
            if (i == exp.length() || c == ')' || c == '+' || c == '-' || c == '*') {
                // + - * 
               
                String s = null;
                Integer n = null;
                if (sb.length() > 0) {
                    String temp = sb.toString();
                    if (map.containsKey(temp)) {
                        n = map.get(temp);
                    } else {
                        s = temp;
                    }
                    sb = new StringBuilder();
                }
                if (number != null) {
                    n = number;
                    number = null;
                }
                if (sign == '+') {
                    if (tempExpression.size() > 0) {
                        stack.push(tempExpression);
                        tempExpression = new ArrayList<>();
                    }
                    if (s != null) {
                        stack.push(List.of(s));
                    }
                    if (n != null) {
                        stack.push(List.of(Integer.toString(n)));
                    }
                } else if (sign == '-') {
                    if (tempExpression.size() > 0) {
                        stack.push(minus(tempExpression));
                        tempExpression = new ArrayList<>();
                    }
                    if (s != null) {
                        stack.push(List.of("-1*" + s));
                    }
                    if (n != null) {
                        stack.push(List.of("-1*" + Integer.toString(n)));
                    }
                } else if (sign == '*') {
                    List<String> prev = stack.pop();
                    if (tempExpression.size() > 0) {
                        stack.push(calc(prev, tempExpression));
                        tempExpression = new ArrayList<>();
                    }
                    if (s != null) {
                        stack.push(calc(prev, List.of(s)));
                    }
                    if (n != null) {
                        stack.push(calc(List.of(Integer.toString(n)), prev));
                    }
                } 
                if (i == exp.length() || c == ')')   {
                    return stack.stream().flatMap(List::stream).collect(Collectors.toList());
                }
                sign = c;
            }
        }
        return new ArrayList<>();
    }

    List<String> compress(List<String> temp) {
        long number = 0l;
        TreeMap<String, Long> map = new TreeMap<>((a, b) -> {
            int degreeA = a.split("\\*").length;
            int degreeB = b.split("\\*").length;
            if (degreeA != degreeB) {
                return degreeB - degreeA;
            }
            return a.compareTo(b);
        });
        for (String t : temp) {
            List<String> base = new ArrayList<>();
            long n = 1l;
            if (t.contains("*")) {
                String[] x = t.split("\\*");
                for (String c : x) {
                    if (Character.isDigit(c.charAt(c.length() - 1))) {
                        n *= Long.parseLong(c);
                    } else {
                        base.add(c);
                    }
                }
            } else {
                if (Character.isDigit(t.charAt(t.length() - 1))) {
                    n = Long.parseLong(t);
                } else {
                    base.add(t);
                }
            }

            if (base.isEmpty()) {
                number += n;
            } else {
                Collections.sort(base);
                String key = String.join("*", base);
                map.put(key, map.getOrDefault(key, 0l) + n);

            }
        }

        List<String> res = new ArrayList<>();
        for (String key : map.keySet()) {
            if (map.get(key) != 0l){
               res.add(map.get(key) + "*" + key);
            }
        }
        if (number != 0l) {
            res.add(Long.toString(number));
        }
        return res;
    }

    List<String> minus (List<String> temp) {
        List<String> res = new ArrayList<>();
        for (int i = 0; i < temp.size(); i++) {
            res.add("-1*" + temp.get(i));
        }
        return res;
    }

    List<String> calc (List<String> a, List<String> b) {
        List<String> res = new ArrayList<>();
        for (String aa : a) {
            for (String bb : b) {
                res.add(aa + "*" + bb);
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0770_BasicCalculatorIv_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0770_basic_calculator_iv/java/Solution0770_BasicCalculatorIv_Approach1Test.java)
- [`Solution0770_BasicCalculatorIv_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0770_basic_calculator_iv/java/Solution0770_BasicCalculatorIv_Approach2Test.java)
- [`Solution0770_BasicCalculatorIv_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0770_basic_calculator_iv/java/Solution0770_BasicCalculatorIv_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
