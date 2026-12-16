package leetcode.stacks_queues.lc_0770_basic_calculator_iv.java;

// Problem: Basic Calculator IV
// Approach 2/3: JAVA CODE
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
