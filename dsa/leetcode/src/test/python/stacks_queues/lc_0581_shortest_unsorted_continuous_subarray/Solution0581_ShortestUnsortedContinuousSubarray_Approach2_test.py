import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0581_shortest_unsorted_continuous_subarray/python'))

import pytest

from Solution0581_ShortestUnsortedContinuousSubarray_Approach2 import Solution0581_ShortestUnsortedContinuousSubarray_Approach2


def test_example1():
    assert Solution0581_ShortestUnsortedContinuousSubarray_Approach2().findUnsortedSubarray([2, 6, 4, 8, 10, 9, 15]) == 5


def test_example2():
    assert Solution0581_ShortestUnsortedContinuousSubarray_Approach2().findUnsortedSubarray([1, 2, 3, 4]) == 0


def test_example3():
    assert Solution0581_ShortestUnsortedContinuousSubarray_Approach2().findUnsortedSubarray([1]) == 0
