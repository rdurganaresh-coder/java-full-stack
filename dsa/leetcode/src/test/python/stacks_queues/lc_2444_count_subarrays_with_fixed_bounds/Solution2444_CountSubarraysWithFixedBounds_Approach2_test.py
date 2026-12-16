import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2444_count_subarrays_with_fixed_bounds/python'))

import pytest

from Solution2444_CountSubarraysWithFixedBounds_Approach2 import Solution2444_CountSubarraysWithFixedBounds_Approach2


def test_example1():
    assert Solution2444_CountSubarraysWithFixedBounds_Approach2().countSubarrays([1, 3, 5, 2, 7, 5], 1, 5) == 2


def test_example2():
    assert Solution2444_CountSubarraysWithFixedBounds_Approach2().countSubarrays([1, 1, 1, 1], 1, 1) == 10
