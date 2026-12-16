import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0728_self_dividing_numbers/python'))

import pytest

from Solution0728_SelfDividingNumbers_Approach2 import Solution0728_SelfDividingNumbers_Approach2


def test_example1():
    assert Solution0728_SelfDividingNumbers_Approach2().selfDividingNumbers(1, 22) == [1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 12, 15, 22]


def test_example2():
    assert Solution0728_SelfDividingNumbers_Approach2().selfDividingNumbers(47, 85) == [48, 55, 66, 77]
