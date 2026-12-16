import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1523_count_odd_numbers_in_an_interval_range/python'))

import pytest

from Solution1523_CountOddNumbersInAnIntervalRange_Approach2 import Solution1523_CountOddNumbersInAnIntervalRange_Approach2


def test_example1():
    assert Solution1523_CountOddNumbersInAnIntervalRange_Approach2().countOdds(3, 7) == 3


def test_example2():
    assert Solution1523_CountOddNumbersInAnIntervalRange_Approach2().countOdds(8, 10) == 1
