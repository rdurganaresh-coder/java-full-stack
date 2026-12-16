import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3034_number_of_subarrays_that_match_a_pattern_i/python'))

import pytest

from Solution3034_NumberOfSubarraysThatMatchAPatternI import Solution3034_NumberOfSubarraysThatMatchAPatternI


def test_example1():
    assert Solution3034_NumberOfSubarraysThatMatchAPatternI().countMatchingSubarrays([1, 2, 3, 4, 5, 6], [1, 1]) == 4


def test_example2():
    assert Solution3034_NumberOfSubarraysThatMatchAPatternI().countMatchingSubarrays([1, 4, 4, 1, 3, 5, 5, 3], [1, 0, -1]) == 2
