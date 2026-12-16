import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3427_sum_of_variable_length_subarrays/python'))

import pytest

from Solution3427_SumOfVariableLengthSubarrays_Approach3 import Solution3427_SumOfVariableLengthSubarrays_Approach3


def test_example1():
    assert Solution3427_SumOfVariableLengthSubarrays_Approach3().subarraySum([2, 3, 1]) == 11


def test_example2():
    assert Solution3427_SumOfVariableLengthSubarrays_Approach3().subarraySum([3, 1, 1, 2]) == 13
