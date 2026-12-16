import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0523_continuous_subarray_sum/python'))

import pytest

from Solution0523_ContinuousSubarraySum_Approach3 import Solution0523_ContinuousSubarraySum_Approach3


def test_example1():
    assert Solution0523_ContinuousSubarraySum_Approach3().checkSubarraySum([23, 2, 4, 6, 7], 6) == True


def test_example2():
    assert Solution0523_ContinuousSubarraySum_Approach3().checkSubarraySum([23, 2, 6, 4, 7], 6) == True


def test_example3():
    assert Solution0523_ContinuousSubarraySum_Approach3().checkSubarraySum([23, 2, 6, 4, 7], 13) == False
