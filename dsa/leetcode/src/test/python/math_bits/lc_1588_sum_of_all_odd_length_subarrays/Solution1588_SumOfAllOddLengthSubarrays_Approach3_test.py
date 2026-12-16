import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1588_sum_of_all_odd_length_subarrays/python'))

import pytest

from Solution1588_SumOfAllOddLengthSubarrays_Approach3 import Solution1588_SumOfAllOddLengthSubarrays_Approach3


def test_example1():
    assert Solution1588_SumOfAllOddLengthSubarrays_Approach3().sumOddLengthSubarrays([1, 4, 2, 5, 3]) == 58


def test_example2():
    assert Solution1588_SumOfAllOddLengthSubarrays_Approach3().sumOddLengthSubarrays([1, 2]) == 3


def test_example3():
    assert Solution1588_SumOfAllOddLengthSubarrays_Approach3().sumOddLengthSubarrays([10, 11, 12]) == 66
