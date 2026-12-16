import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1630_arithmetic_subarrays/python'))

import pytest

from Solution1630_ArithmeticSubarrays_Approach1 import Solution1630_ArithmeticSubarrays_Approach1


def test_example1():
    assert Solution1630_ArithmeticSubarrays_Approach1().checkArithmeticSubarrays([4, 6, 5, 9, 3, 7], [0, 0, 2], [2, 3, 5]) == [True, False, True]


def test_example2():
    assert Solution1630_ArithmeticSubarrays_Approach1().checkArithmeticSubarrays([-12, -9, -3, -12, -6, 15, 20, -25, -20, -15, -10], [0, 1, 6, 4, 8, 7], [4, 4, 9, 7, 9, 10]) == [False, True, False, False, True, True]
