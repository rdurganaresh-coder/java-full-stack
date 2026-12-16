import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3468_find_the_number_of_copy_arrays/python'))

import pytest

from Solution3468_FindTheNumberOfCopyArrays_Approach1 import Solution3468_FindTheNumberOfCopyArrays_Approach1


def test_example1():
    assert Solution3468_FindTheNumberOfCopyArrays_Approach1().countArrays([1, 2, 3, 4], [[1, 2], [2, 3], [3, 4], [4, 5]]) == 2


def test_example2():
    assert Solution3468_FindTheNumberOfCopyArrays_Approach1().countArrays([1, 2, 3, 4], [[1, 10], [2, 9], [3, 8], [4, 7]]) == 4


def test_example3():
    assert Solution3468_FindTheNumberOfCopyArrays_Approach1().countArrays([1, 2, 1, 2], [[1, 1], [2, 3], [3, 3], [2, 3]]) == 0
