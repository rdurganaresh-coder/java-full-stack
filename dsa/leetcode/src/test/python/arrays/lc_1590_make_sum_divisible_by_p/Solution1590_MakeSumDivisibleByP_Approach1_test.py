import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1590_make_sum_divisible_by_p/python'))

import pytest

from Solution1590_MakeSumDivisibleByP_Approach1 import Solution1590_MakeSumDivisibleByP_Approach1


def test_example1():
    assert Solution1590_MakeSumDivisibleByP_Approach1().minSubarray([3, 1, 4, 2], 6) == 1


def test_example2():
    assert Solution1590_MakeSumDivisibleByP_Approach1().minSubarray([6, 3, 5, 2], 9) == 2


def test_example3():
    assert Solution1590_MakeSumDivisibleByP_Approach1().minSubarray([1, 2, 3], 3) == 0
