import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3487_maximum_unique_subarray_sum_after_deletion/python'))

import pytest

from Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3 import Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3


def test_example1():
    assert Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3().maxSum([1, 2, 3, 4, 5]) == 15


def test_example2():
    assert Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3().maxSum([1, 1, 0, 1, 1]) == 1


def test_example3():
    assert Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3().maxSum([1, 2, -1, -2, 1, 0, -1]) == 3
