import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1922_count_good_numbers/python'))

import pytest

from Solution1922_CountGoodNumbers_Approach2 import Solution1922_CountGoodNumbers_Approach2


def test_example1():
    assert Solution1922_CountGoodNumbers_Approach2().countGoodNumbers(1) == 5


def test_example2():
    assert Solution1922_CountGoodNumbers_Approach2().countGoodNumbers(4) == 400


def test_example3():
    assert Solution1922_CountGoodNumbers_Approach2().countGoodNumbers(50) == 564908303
