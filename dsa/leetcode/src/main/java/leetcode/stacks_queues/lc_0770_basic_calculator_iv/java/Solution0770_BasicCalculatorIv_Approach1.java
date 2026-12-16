package leetcode.stacks_queues.lc_0770_basic_calculator_iv.java;

// Problem: Basic Calculator IV
// Approach 1/3: Symbolic Expression Evaluation with Variable Substitution (LeetCode 770)
// Source: https://leetcode.com/problems/basic-calculator-iv/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #770 - Basic Calculator IV (Hard)
 *
 * Given an expression such as expression = "e + 8 - a + 5" and an evaluation map such as {"e": 1} (given in
 * terms of evalvars = ["e"] and evalints = [1]), return a list of tokens representing the simplified
 * expression, such as ["-1*a","14"]
 *
 * - An expression alternates chunks and symbols, with a space separating each chunk and symbol.
 *
 * - A chunk is either an expression in parentheses, a variable, or a non-negative integer.
 *
 * - A variable is a string of lowercase letters (not including digits.) Note that variables can be multiple
 * letters, and note that variables never have a leading coefficient or unary operator like "2x" or "-x".
 *
 * Expressions are evaluated in the usual order: brackets first, then multiplication, then addition and
 * subtraction.
 *
 * - For example, expression = "1 + 2 * 3" has an answer of ["7"].
 *
 * The format of the output is as follows:
 *
 * - For each term of free variables with a non-zero coefficient, we write the free variables within a term
 * in sorted order lexicographically.
 *
 * - For example, we would never write a term like "b*a*c", only "a*b*c".
 *
 * - Terms have degrees equal to the number of free variables being multiplied, counting multiplicity. We
 * write the largest degree terms of our answer first, breaking ties by lexicographic order ignoring the
 * leading coefficient of the term.
 *
 * - For example, "a*a*b*c" has degree 4.
 *
 * - The leading coefficient of the term is placed directly to the left with an asterisk separating it from
 * the variables (if they exist.) A leading coefficient of 1 is still printed.
 *
 * - An example of a well-formatted answer is ["-2*a*a*a", "3*a*a*b", "3*b*b", "4*a", "5*c", "-6"].
 *
 * - Terms (including constant terms) with coefficient 0 are not included.
 *
 * - For example, an expression of "0" has an output of [].
 *
 * Note: You may assume that the given expression is always valid. All intermediate results will be in the
 * range of [-2^31, 2^31 - 1].
 *
 * Example 1:
 *
 * Input: expression = "e + 8 - a + 5", evalvars = ["e"], evalints = [1]
 * Output: ["-1*a","14"]
 *
 * Example 2:
 *
 * Input: expression = "e - 8 + temperature - pressure", evalvars = ["e", "temperature"], evalints = [1, 12]
 * Output: ["-1*pressure","5"]
 *
 * Example 3:
 *
 * Input: expression = "(e + 8) * (e - 8)", evalvars = [], evalints = []
 * Output: ["1*e*e","-64"]
 *
 * Constraints:
 *
 * - 1 <= expression.length <= 250
 *
 * - expression consists of lowercase English letters, digits, '+', '-', '*', '(', ')', ' '.
 *
 * - expression does not contain any leading or trailing spaces.
 *
 * - All the tokens in expression are separated by a single space.
 *
 * - 0 <= evalvars.length <= 100
 *
 * - 1 <= evalvars[i].length <= 20
 *
 * - evalvars[i] consists of lowercase English letters.
 *
 * - evalints.length == evalvars.length
 *
 * - -100 <= evalints[i] <= 100
 */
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
