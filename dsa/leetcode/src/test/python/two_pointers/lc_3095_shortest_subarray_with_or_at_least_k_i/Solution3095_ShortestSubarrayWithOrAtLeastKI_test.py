import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3095_shortest_subarray_with_or_at_least_k_i/python'))

import pytest

from Solution3095_ShortestSubarrayWithOrAtLeastKI import Solution3095_ShortestSubarrayWithOrAtLeastKI


def test_example1():
    assert Solution3095_ShortestSubarrayWithOrAtLeastKI().minimumSubarrayLength([1, 2, 3], 2) == 1


def test_example2():
    assert Solution3095_ShortestSubarrayWithOrAtLeastKI().minimumSubarrayLength([2, 1, 8], 10) == 3


def test_example3():
    assert Solution3095_ShortestSubarrayWithOrAtLeastKI().minimumSubarrayLength([1, 2], 0) == 1
