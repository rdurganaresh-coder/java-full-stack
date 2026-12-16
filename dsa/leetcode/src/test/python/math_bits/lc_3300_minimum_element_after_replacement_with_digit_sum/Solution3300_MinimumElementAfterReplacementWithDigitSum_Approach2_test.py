import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3300_minimum_element_after_replacement_with_digit_sum/python'))

import pytest

from Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2 import Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2


def test_example1():
    assert Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2().minElement([10, 12, 13, 14]) == 1


def test_example2():
    assert Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2().minElement([1, 2, 3, 4]) == 1


def test_example3():
    assert Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2().minElement([999, 19, 199]) == 10
