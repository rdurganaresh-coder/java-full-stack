import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1574_shortest_subarray_to_be_removed_to_make_array_sorted/python'))

import pytest

from Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2 import Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2


def test_example1():
    assert Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2().findLengthOfShortestSubarray([1, 2, 3, 10, 4, 2, 3, 5]) == 3


def test_example2():
    assert Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2().findLengthOfShortestSubarray([5, 4, 3, 2, 1]) == 4


def test_example3():
    assert Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2().findLengthOfShortestSubarray([1, 2, 3]) == 0
