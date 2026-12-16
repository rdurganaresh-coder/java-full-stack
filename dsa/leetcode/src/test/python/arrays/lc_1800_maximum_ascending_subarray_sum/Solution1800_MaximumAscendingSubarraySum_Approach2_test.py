import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1800_maximum_ascending_subarray_sum/python'))

import pytest

from Solution1800_MaximumAscendingSubarraySum_Approach2 import Solution1800_MaximumAscendingSubarraySum_Approach2


def test_example1():
    assert Solution1800_MaximumAscendingSubarraySum_Approach2().maxAscendingSum([10, 20, 30, 5, 10, 50]) == 65


def test_example2():
    assert Solution1800_MaximumAscendingSubarraySum_Approach2().maxAscendingSum([10, 20, 30, 40, 50]) == 150


def test_example3():
    assert Solution1800_MaximumAscendingSubarraySum_Approach2().maxAscendingSum([12, 17, 15, 13, 10, 11, 12]) == 33
