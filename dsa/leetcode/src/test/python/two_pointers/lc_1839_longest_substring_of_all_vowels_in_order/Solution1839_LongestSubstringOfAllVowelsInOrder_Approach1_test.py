import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1839_longest_substring_of_all_vowels_in_order/python'))

import pytest

from Solution1839_LongestSubstringOfAllVowelsInOrder_Approach1 import Solution1839_LongestSubstringOfAllVowelsInOrder_Approach1


def test_example1():
    assert Solution1839_LongestSubstringOfAllVowelsInOrder_Approach1().longestBeautifulSubstring('aeiaaioaaaaeiiiiouuuooaauuaeiu') == 13


def test_example2():
    assert Solution1839_LongestSubstringOfAllVowelsInOrder_Approach1().longestBeautifulSubstring('aeeeiiiioooauuuaeiou') == 5


def test_example3():
    assert Solution1839_LongestSubstringOfAllVowelsInOrder_Approach1().longestBeautifulSubstring('a') == 0
