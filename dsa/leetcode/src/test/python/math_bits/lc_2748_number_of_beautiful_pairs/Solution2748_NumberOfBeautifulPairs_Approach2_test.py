import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2748_number_of_beautiful_pairs/python'))

import pytest

from Solution2748_NumberOfBeautifulPairs_Approach2 import Solution2748_NumberOfBeautifulPairs_Approach2


def test_example1():
    assert Solution2748_NumberOfBeautifulPairs_Approach2().countBeautifulPairs([2, 5, 1, 4]) == 5


def test_example2():
    assert Solution2748_NumberOfBeautifulPairs_Approach2().countBeautifulPairs([11, 21, 12]) == 2
