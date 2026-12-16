import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2354_number_of_excellent_pairs/python'))

import pytest

from Solution2354_NumberOfExcellentPairs import Solution2354_NumberOfExcellentPairs


def test_example1():
    assert Solution2354_NumberOfExcellentPairs().countExcellentPairs([1, 2, 3, 1], 3) == 5


def test_example2():
    assert Solution2354_NumberOfExcellentPairs().countExcellentPairs([5, 1, 1], 10) == 0
