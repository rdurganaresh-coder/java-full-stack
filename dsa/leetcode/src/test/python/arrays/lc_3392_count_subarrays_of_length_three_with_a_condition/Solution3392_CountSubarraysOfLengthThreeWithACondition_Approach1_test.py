import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3392_count_subarrays_of_length_three_with_a_condition/python'))

import pytest

from Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1 import Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1


def test_example1():
    assert Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1().countSubarrays([1, 2, 1, 4, 1]) == 1


def test_example2():
    assert Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1().countSubarrays([1, 1, 1]) == 0
