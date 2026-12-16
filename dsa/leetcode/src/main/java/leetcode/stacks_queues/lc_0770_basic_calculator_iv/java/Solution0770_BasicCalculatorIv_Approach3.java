package leetcode.stacks_queues.lc_0770_basic_calculator_iv.java;

// Problem: Basic Calculator IV
// Approach 3/3: Java Solution, Straight forward, On top of other Basic Calculator questions. 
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
