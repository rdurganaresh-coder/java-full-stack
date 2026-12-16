import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1930_unique_length_3_palindromic_subsequences/python'))

import pytest

from Solution1930_UniqueLength3PalindromicSubsequences_Approach1 import Solution1930_UniqueLength3PalindromicSubsequences_Approach1


def test_example1():
    assert Solution1930_UniqueLength3PalindromicSubsequences_Approach1().countPalindromicSubsequence('aabca') == 3


def test_example2():
    assert Solution1930_UniqueLength3PalindromicSubsequences_Approach1().countPalindromicSubsequence('adc') == 0


def test_example3():
    assert Solution1930_UniqueLength3PalindromicSubsequences_Approach1().countPalindromicSubsequence('bbcbaba') == 4
