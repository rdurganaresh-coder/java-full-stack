import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2845_count_of_interesting_subarrays/python'))

import pytest

from Solution2845_CountOfInterestingSubarrays_Approach1 import Solution2845_CountOfInterestingSubarrays_Approach1


def test_example1():
    assert Solution2845_CountOfInterestingSubarrays_Approach1().countInterestingSubarrays([3, 2, 4], 2, 1) == 3


def test_example2():
    assert Solution2845_CountOfInterestingSubarrays_Approach1().countInterestingSubarrays([3, 1, 9, 6], 3, 0) == 2
