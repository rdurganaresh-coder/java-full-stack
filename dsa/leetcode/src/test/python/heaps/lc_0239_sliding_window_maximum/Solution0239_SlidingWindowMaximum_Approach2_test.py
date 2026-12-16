import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0239_sliding_window_maximum/python'))

import pytest

from Solution0239_SlidingWindowMaximum_Approach2 import Solution0239_SlidingWindowMaximum_Approach2


def test_example1():
    assert Solution0239_SlidingWindowMaximum_Approach2().maxSlidingWindow([1, 3, -1, -3, 5, 3, 6, 7], 3) == [3, 3, 5, 5, 6, 7]


def test_example2():
    assert Solution0239_SlidingWindowMaximum_Approach2().maxSlidingWindow([1], 1) == [1]
