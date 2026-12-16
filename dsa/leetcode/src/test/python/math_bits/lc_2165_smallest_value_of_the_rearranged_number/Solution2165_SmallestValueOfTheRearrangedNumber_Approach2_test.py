import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2165_smallest_value_of_the_rearranged_number/python'))

import pytest

from Solution2165_SmallestValueOfTheRearrangedNumber_Approach2 import Solution2165_SmallestValueOfTheRearrangedNumber_Approach2


def test_example1():
    assert Solution2165_SmallestValueOfTheRearrangedNumber_Approach2().smallestNumber(310) == 103


def test_example2():
    assert Solution2165_SmallestValueOfTheRearrangedNumber_Approach2().smallestNumber(-7605) == -7650
