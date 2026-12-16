import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2343_query_kth_smallest_trimmed_number/python'))

import pytest

from Solution2343_QueryKthSmallestTrimmedNumber import Solution2343_QueryKthSmallestTrimmedNumber


def test_example1():
    assert Solution2343_QueryKthSmallestTrimmedNumber().smallestTrimmedNumbers(['102', '473', '251', '814'], [[1, 1], [2, 3], [4, 2], [1, 2]]) == [2, 2, 1, 0]


def test_example2():
    assert Solution2343_QueryKthSmallestTrimmedNumber().smallestTrimmedNumbers(['24', '37', '96', '04'], [[2, 1], [2, 2]]) == [3, 0]
