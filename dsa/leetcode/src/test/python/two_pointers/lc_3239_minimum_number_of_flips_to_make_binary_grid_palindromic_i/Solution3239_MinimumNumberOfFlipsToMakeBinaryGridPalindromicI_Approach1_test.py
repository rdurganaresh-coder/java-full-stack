import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3239_minimum_number_of_flips_to_make_binary_grid_palindromic_i/python'))

import pytest

from Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI_Approach1 import Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI_Approach1


def test_example1():
    assert Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI_Approach1().minFlips([[1, 0, 0], [0, 0, 0], [0, 0, 1]]) == 2


def test_example2():
    assert Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI_Approach1().minFlips([[0, 1], [0, 1], [0, 0]]) == 1


def test_example3():
    assert Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI_Approach1().minFlips([[1], [0]]) == 0
