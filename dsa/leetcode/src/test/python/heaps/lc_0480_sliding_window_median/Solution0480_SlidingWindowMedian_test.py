import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0480_sliding_window_median/python'))

import pytest

from Solution0480_SlidingWindowMedian import Solution0480_SlidingWindowMedian


def test_example1():
    assert Solution0480_SlidingWindowMedian().medianSlidingWindow([1, 3, -1, -3, 5, 3, 6, 7], 3) == [1.0, -1.0, -1.0, 3.0, 5.0, 6.0]


def test_example2():
    assert Solution0480_SlidingWindowMedian().medianSlidingWindow([1, 2, 3, 4, 2, 3, 1, 4, 2], 3) == [2.0, 3.0, 3.0, 3.0, 2.0, 3.0, 2.0]
