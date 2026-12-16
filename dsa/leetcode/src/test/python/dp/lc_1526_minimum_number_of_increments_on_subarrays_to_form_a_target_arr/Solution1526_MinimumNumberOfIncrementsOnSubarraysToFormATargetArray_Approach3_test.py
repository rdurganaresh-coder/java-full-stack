import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1526_minimum_number_of_increments_on_subarrays_to_form_a_target_arr/python'))

import pytest

from Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3 import Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3


def test_example1():
    assert Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3().minNumberOperations([1, 2, 3, 2, 1]) == 3


def test_example2():
    assert Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3().minNumberOperations([3, 1, 1, 2]) == 4


def test_example3():
    assert Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3().minNumberOperations([3, 1, 5, 4, 2]) == 7
