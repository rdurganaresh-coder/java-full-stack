import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2537_count_the_number_of_good_subarrays/python'))

import pytest

from Solution2537_CountTheNumberOfGoodSubarrays_Approach1 import Solution2537_CountTheNumberOfGoodSubarrays_Approach1


def test_example1():
    assert Solution2537_CountTheNumberOfGoodSubarrays_Approach1().countGood([1, 1, 1, 1, 1], 10) == 1


def test_example2():
    assert Solution2537_CountTheNumberOfGoodSubarrays_Approach1().countGood([3, 1, 4, 3, 2, 2, 4], 2) == 4
