import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0862_shortest_subarray_with_sum_at_least_k/python'))

import pytest

from Solution0862_ShortestSubarrayWithSumAtLeastK_Approach2 import Solution0862_ShortestSubarrayWithSumAtLeastK_Approach2


def test_example1():
    assert Solution0862_ShortestSubarrayWithSumAtLeastK_Approach2().shortestSubarray([1], 1) == 1


def test_example2():
    assert Solution0862_ShortestSubarrayWithSumAtLeastK_Approach2().shortestSubarray([1, 2], 4) == -1


def test_example3():
    assert Solution0862_ShortestSubarrayWithSumAtLeastK_Approach2().shortestSubarray([2, -1, 2], 3) == 3
