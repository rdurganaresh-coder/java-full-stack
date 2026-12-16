import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2488_count_subarrays_with_median_k/python'))

import pytest

from Solution2488_CountSubarraysWithMedianK import Solution2488_CountSubarraysWithMedianK


def test_example1():
    assert Solution2488_CountSubarraysWithMedianK().countSubarrays([3, 2, 1, 4, 5], 4) == 3


def test_example2():
    assert Solution2488_CountSubarraysWithMedianK().countSubarrays([2, 3, 1], 3) == 1
