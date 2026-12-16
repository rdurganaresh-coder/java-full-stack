import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3434_maximum_frequency_after_subarray_operation/python'))

import pytest

from Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach1 import Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach1


def test_example1():
    assert Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach1().maxFrequency([1, 2, 3, 4, 5, 6], 1) == 2


def test_example2():
    assert Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach1().maxFrequency([10, 2, 3, 4, 5, 5, 4, 3, 2, 2], 10) == 4
