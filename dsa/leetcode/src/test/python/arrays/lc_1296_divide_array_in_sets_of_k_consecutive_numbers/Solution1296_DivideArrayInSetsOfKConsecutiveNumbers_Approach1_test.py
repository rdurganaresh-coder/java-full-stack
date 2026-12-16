import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1296_divide_array_in_sets_of_k_consecutive_numbers/python'))

import pytest

from Solution1296_DivideArrayInSetsOfKConsecutiveNumbers_Approach1 import Solution1296_DivideArrayInSetsOfKConsecutiveNumbers_Approach1


def test_example1():
    assert Solution1296_DivideArrayInSetsOfKConsecutiveNumbers_Approach1().isPossibleDivide([1, 2, 3, 3, 4, 4, 5, 6], 4) == True


def test_example2():
    assert Solution1296_DivideArrayInSetsOfKConsecutiveNumbers_Approach1().isPossibleDivide([3, 2, 1, 2, 3, 4, 3, 4, 5, 9, 10, 11], 3) == True


def test_example3():
    assert Solution1296_DivideArrayInSetsOfKConsecutiveNumbers_Approach1().isPossibleDivide([1, 2, 3, 4], 3) == False
