import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3162_find_the_number_of_good_pairs_i/python'))

import pytest

from Solution3162_FindTheNumberOfGoodPairsI import Solution3162_FindTheNumberOfGoodPairsI


def test_example1():
    assert Solution3162_FindTheNumberOfGoodPairsI().numberOfPairs([1, 3, 4], [1, 3, 4], 1) == 5


def test_example2():
    assert Solution3162_FindTheNumberOfGoodPairsI().numberOfPairs([1, 2, 4, 12], [2, 4], 3) == 2
