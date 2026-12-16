import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0084_largest_rectangle_in_histogram/python'))

import pytest

from Solution0084_LargestRectangleInHistogram_Approach1 import Solution0084_LargestRectangleInHistogram_Approach1


def test_example1():
    assert Solution0084_LargestRectangleInHistogram_Approach1().largestRectangleArea([2, 1, 5, 6, 2, 3]) == 10


def test_example2():
    assert Solution0084_LargestRectangleInHistogram_Approach1().largestRectangleArea([2, 4]) == 4
