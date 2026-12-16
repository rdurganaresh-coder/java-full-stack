import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2341_maximum_number_of_pairs_in_array/python'))

import pytest

from Solution2341_MaximumNumberOfPairsInArray import Solution2341_MaximumNumberOfPairsInArray


def test_example1():
    assert Solution2341_MaximumNumberOfPairsInArray().numberOfPairs([1, 3, 2, 1, 3, 2, 2]) == [3, 1]


def test_example2():
    assert Solution2341_MaximumNumberOfPairsInArray().numberOfPairs([1, 1]) == [1, 0]


def test_example3():
    assert Solution2341_MaximumNumberOfPairsInArray().numberOfPairs([0]) == [0, 1]
