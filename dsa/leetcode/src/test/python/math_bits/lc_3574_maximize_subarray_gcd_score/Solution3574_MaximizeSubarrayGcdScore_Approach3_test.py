import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3574_maximize_subarray_gcd_score/python'))

import pytest

from Solution3574_MaximizeSubarrayGcdScore_Approach3 import Solution3574_MaximizeSubarrayGcdScore_Approach3


def test_example1():
    assert Solution3574_MaximizeSubarrayGcdScore_Approach3().maxGCDScore([2, 4], 1) == 8


def test_example2():
    assert Solution3574_MaximizeSubarrayGcdScore_Approach3().maxGCDScore([3, 5, 7], 2) == 14


def test_example3():
    assert Solution3574_MaximizeSubarrayGcdScore_Approach3().maxGCDScore([5, 5, 5], 1) == 15
