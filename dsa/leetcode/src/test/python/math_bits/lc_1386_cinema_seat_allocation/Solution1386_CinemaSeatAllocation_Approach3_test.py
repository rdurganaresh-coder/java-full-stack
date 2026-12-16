import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1386_cinema_seat_allocation/python'))

import pytest

from Solution1386_CinemaSeatAllocation_Approach3 import Solution1386_CinemaSeatAllocation_Approach3


def test_example1():
    assert Solution1386_CinemaSeatAllocation_Approach3().maxNumberOfFamilies(3, [[1, 2], [1, 3], [1, 8], [2, 6], [3, 1], [3, 10]]) == 4


def test_example2():
    assert Solution1386_CinemaSeatAllocation_Approach3().maxNumberOfFamilies(2, [[2, 1], [1, 8], [2, 6]]) == 2


def test_example3():
    assert Solution1386_CinemaSeatAllocation_Approach3().maxNumberOfFamilies(4, [[4, 3], [1, 4], [4, 6], [1, 7]]) == 4
