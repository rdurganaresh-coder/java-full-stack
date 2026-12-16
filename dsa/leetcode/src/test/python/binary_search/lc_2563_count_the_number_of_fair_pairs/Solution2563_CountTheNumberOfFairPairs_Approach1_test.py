import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2563_count_the_number_of_fair_pairs/python'))

import pytest

from Solution2563_CountTheNumberOfFairPairs_Approach1 import Solution2563_CountTheNumberOfFairPairs_Approach1


def test_example1():
    assert Solution2563_CountTheNumberOfFairPairs_Approach1().countFairPairs([0, 1, 7, 4, 4, 5], 3, 6) == 6


def test_example2():
    assert Solution2563_CountTheNumberOfFairPairs_Approach1().countFairPairs([1, 7, 9, 2, 5], 11, 11) == 1
