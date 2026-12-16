package codeforces.strings.cf_00002_2_71a_way_too_long_words.java;

// Codeforces 2: 71A - Way Too Long Words
// URL: https://codeforces.com/problemset/problem/71/A

/*
 * Time Limit: 1 second | Memory Limit: 256 megabytes
 *
 * ### Problem Statement
 *
 * Sometimes some words like " localization " or " internationalization " are so long that writing them many times in one text is quite tiresome.
 *
 * Let's consider a word too long , if its length is strictly more than 10 characters. All too long words should be replaced with a special abbreviation.
 *
 * This abbreviation is made like this: we write down the first and the last letter of a word and between them we write the number of letters between the first and the last letters. That number is in decimal system and doesn't contain any leading zeroes.
 *
 * Thus, " localization " will be spelt as " l10n ", and " internationalization » will be spelt as " i18n ".
 *
 * You are suggested to automatize the process of changing the words with abbreviations. At that all too long words should be replaced by the abbreviation and the words that are not too long should not undergo any changes.
 *
 * ### Input
 *
 * The first line contains an integer n ( 1 ≤ n ≤ 100 ). Each of the following n lines contains one word. All the words consist of lowercase Latin letters and possess the lengths of from 1 to 100 characters.
 *
 * ### Output
 *
 * Print n lines. The i -th line should contain the result of replacing of the i -th word from the input data.
 *
 * ### Examples
 *
 * Example 1 Input:
 *
 * 4
 * word
 * localization
 * internationalization
 * pneumonoultramicroscopicsilicovolcanoconiosis
 *
 * Example 1 Output:
 *
 * word
 * l10n
 * i18n
 * p43s
 */

import java.io.*;
import java.util.*;
import java.util.Scanner;

public class CF_00002_2_71A_Way_Too_Long_Words {
    public static void solve() {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        for (int i = 0; i < n; i++) {
            String word = scanner.nextLine().trim();
            System.out.println(abbreviateWord(word));
        }
    }

    private static String abbreviateWord(String word) {
        if (word.length() > 10) {
            return word.charAt(0) + String.valueOf(word.length() - 2) + word.charAt(word.length() - 1);
        }
        return word;
    }

    public static void main(String[] args) {
        solve();
    }
}
