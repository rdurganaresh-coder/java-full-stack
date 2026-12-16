import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2302_count_subarrays_with_score_less_than_k/python'))

import pytest

from Solution2302_CountSubarraysWithScoreLessThanK_Approach3 import Solution2302_CountSubarraysWithScoreLessThanK_Approach3


def test_example1():
    assert Solution2302_CountSubarraysWithScoreLessThanK_Approach3().countSubarrays([2, 1, 4, 3, 5], 10) == 6


def test_example2():
    assert Solution2302_CountSubarraysWithScoreLessThanK_Approach3().countSubarrays([1, 1, 1], 5) == 5
