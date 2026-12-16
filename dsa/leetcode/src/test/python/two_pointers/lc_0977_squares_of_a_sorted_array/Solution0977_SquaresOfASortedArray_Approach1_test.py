import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0977_squares_of_a_sorted_array/python'))

import pytest

from Solution0977_SquaresOfASortedArray_Approach1 import Solution0977_SquaresOfASortedArray_Approach1


def test_example1():
    assert Solution0977_SquaresOfASortedArray_Approach1().sortedSquares([-4, -1, 0, 3, 10]) == [0, 1, 9, 16, 100]


def test_example2():
    assert Solution0977_SquaresOfASortedArray_Approach1().sortedSquares([-7, -3, 2, 3, 11]) == [4, 9, 9, 49, 121]
