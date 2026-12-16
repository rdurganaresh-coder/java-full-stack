import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2348_number_of_zero_filled_subarrays/python'))

import pytest

from Solution2348_NumberOfZeroFilledSubarrays_Approach1 import Solution2348_NumberOfZeroFilledSubarrays_Approach1


def test_example1():
    assert Solution2348_NumberOfZeroFilledSubarrays_Approach1().zeroFilledSubarray([1, 3, 0, 0, 2, 0, 0, 4]) == 6


def test_example2():
    assert Solution2348_NumberOfZeroFilledSubarrays_Approach1().zeroFilledSubarray([0, 0, 0, 2, 0, 0]) == 9


def test_example3():
    assert Solution2348_NumberOfZeroFilledSubarrays_Approach1().zeroFilledSubarray([2, 10, 2019]) == 0
