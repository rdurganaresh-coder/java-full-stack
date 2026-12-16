import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0136_single_number/python'))

import pytest

from Solution0136_SingleNumber_Approach1 import Solution0136_SingleNumber_Approach1


def test_example1():
    assert Solution0136_SingleNumber_Approach1().singleNumber([2, 2, 1]) == 1


def test_example2():
    assert Solution0136_SingleNumber_Approach1().singleNumber([4, 1, 2, 1, 2]) == 4


def test_example3():
    assert Solution0136_SingleNumber_Approach1().singleNumber([1]) == 1
