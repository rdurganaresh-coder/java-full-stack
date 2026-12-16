import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2762_continuous_subarrays/python'))

import pytest

from Solution2762_ContinuousSubarrays_Approach2 import Solution2762_ContinuousSubarrays_Approach2


def test_example1():
    assert Solution2762_ContinuousSubarrays_Approach2().continuousSubarrays([5, 4, 2, 4]) == 8


def test_example2():
    assert Solution2762_ContinuousSubarrays_Approach2().continuousSubarrays([1, 2, 3]) == 6
