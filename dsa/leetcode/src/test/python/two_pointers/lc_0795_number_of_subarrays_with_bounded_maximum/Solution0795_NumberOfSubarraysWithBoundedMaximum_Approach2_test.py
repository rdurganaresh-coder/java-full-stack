import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0795_number_of_subarrays_with_bounded_maximum/python'))

import pytest

from Solution0795_NumberOfSubarraysWithBoundedMaximum_Approach2 import Solution0795_NumberOfSubarraysWithBoundedMaximum_Approach2


def test_example1():
    assert Solution0795_NumberOfSubarraysWithBoundedMaximum_Approach2().numSubarrayBoundedMax([2, 1, 4, 3], 2, 3) == 3


def test_example2():
    assert Solution0795_NumberOfSubarraysWithBoundedMaximum_Approach2().numSubarrayBoundedMax([2, 9, 2, 5, 6], 2, 8) == 7
