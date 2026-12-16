import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3240_minimum_number_of_flips_to_make_binary_grid_palindromic_ii/python'))

import pytest

from Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi import Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi


def test_example1():
    assert Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi().minFlips([[1, 0, 0], [0, 1, 0], [0, 0, 1]]) == 3


def test_example2():
    assert Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi().minFlips([[0, 1], [0, 1], [0, 0]]) == 2


def test_example3():
    assert Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi().minFlips([[1], [1]]) == 2
