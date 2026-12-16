import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3097_shortest_subarray_with_or_at_least_k_ii/python'))

import pytest

from Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach2 import Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach2


def test_example1():
    assert Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach2().minimumSubarrayLength([1, 2, 3], 2) == 1


def test_example2():
    assert Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach2().minimumSubarrayLength([2, 1, 8], 10) == 3


def test_example3():
    assert Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach2().minimumSubarrayLength([1, 2], 0) == 1
