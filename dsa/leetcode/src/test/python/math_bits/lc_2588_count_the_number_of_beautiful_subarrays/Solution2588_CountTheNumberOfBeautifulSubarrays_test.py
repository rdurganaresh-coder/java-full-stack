import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2588_count_the_number_of_beautiful_subarrays/python'))

import pytest

from Solution2588_CountTheNumberOfBeautifulSubarrays import Solution2588_CountTheNumberOfBeautifulSubarrays


def test_example1():
    assert Solution2588_CountTheNumberOfBeautifulSubarrays().beautifulSubarrays([4, 3, 1, 2, 4]) == 2


def test_example2():
    assert Solution2588_CountTheNumberOfBeautifulSubarrays().beautifulSubarrays([1, 10, 4]) == 0
