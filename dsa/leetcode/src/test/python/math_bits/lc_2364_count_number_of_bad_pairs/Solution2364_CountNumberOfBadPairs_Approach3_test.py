import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2364_count_number_of_bad_pairs/python'))

import pytest

from Solution2364_CountNumberOfBadPairs_Approach3 import Solution2364_CountNumberOfBadPairs_Approach3


def test_example1():
    assert Solution2364_CountNumberOfBadPairs_Approach3().countBadPairs([4, 1, 3, 3]) == 5


def test_example2():
    assert Solution2364_CountNumberOfBadPairs_Approach3().countBadPairs([1, 2, 3, 4, 5]) == 0
