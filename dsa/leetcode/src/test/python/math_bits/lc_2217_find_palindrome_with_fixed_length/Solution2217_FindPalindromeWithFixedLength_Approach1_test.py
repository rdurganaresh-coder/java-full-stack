import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2217_find_palindrome_with_fixed_length/python'))

import pytest

from Solution2217_FindPalindromeWithFixedLength_Approach1 import Solution2217_FindPalindromeWithFixedLength_Approach1


def test_example1():
    assert Solution2217_FindPalindromeWithFixedLength_Approach1().kthPalindrome([1, 2, 3, 4, 5, 90], 3) == [101, 111, 121, 131, 141, 999]


def test_example2():
    assert Solution2217_FindPalindromeWithFixedLength_Approach1().kthPalindrome([2, 4, 6], 4) == [1111, 1331, 1551]
