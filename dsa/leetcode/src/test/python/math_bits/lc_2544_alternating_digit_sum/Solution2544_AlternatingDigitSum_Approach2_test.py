import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2544_alternating_digit_sum/python'))

import pytest

from Solution2544_AlternatingDigitSum_Approach2 import Solution2544_AlternatingDigitSum_Approach2


def test_example1():
    assert Solution2544_AlternatingDigitSum_Approach2().alternateDigitSum(521) == 4


def test_example2():
    assert Solution2544_AlternatingDigitSum_Approach2().alternateDigitSum(111) == 1


def test_example3():
    assert Solution2544_AlternatingDigitSum_Approach2().alternateDigitSum(886996) == 0
