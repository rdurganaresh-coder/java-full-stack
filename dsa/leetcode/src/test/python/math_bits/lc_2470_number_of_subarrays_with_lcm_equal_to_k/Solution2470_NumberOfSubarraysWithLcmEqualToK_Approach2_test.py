import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2470_number_of_subarrays_with_lcm_equal_to_k/python'))

import pytest

from Solution2470_NumberOfSubarraysWithLcmEqualToK_Approach2 import Solution2470_NumberOfSubarraysWithLcmEqualToK_Approach2


def test_example1():
    assert Solution2470_NumberOfSubarraysWithLcmEqualToK_Approach2().subarrayLCM([3, 6, 2, 7, 1], 6) == 4


def test_example2():
    assert Solution2470_NumberOfSubarraysWithLcmEqualToK_Approach2().subarrayLCM([3], 2) == 0
