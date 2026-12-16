import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1371_find_the_longest_substring_containing_vowels_in_even_counts/python'))

import pytest

from Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts import Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts


def test_example1():
    assert Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts().findTheLongestSubstring('eleetminicoworoep') == 13


def test_example2():
    assert Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts().findTheLongestSubstring('leetcodeisgreat') == 5


def test_example3():
    assert Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts().findTheLongestSubstring('bcbcbc') == 6
