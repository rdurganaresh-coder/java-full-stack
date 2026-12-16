import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2447_number_of_subarrays_with_gcd_equal_to_k/python'))

import pytest

from Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2 import Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2


def test_example1():
    assert Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2().subarrayGCD([9, 3, 1, 2, 6, 3], 3) == 4


def test_example2():
    assert Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach2().subarrayGCD([4], 7) == 0
