import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1636_sort_array_by_increasing_frequency/python'))

import pytest

from Solution1636_SortArrayByIncreasingFrequency import Solution1636_SortArrayByIncreasingFrequency


def test_example1():
    assert Solution1636_SortArrayByIncreasingFrequency().frequencySort([1, 1, 2, 2, 2, 3]) == [3, 1, 1, 2, 2, 2]


def test_example2():
    assert Solution1636_SortArrayByIncreasingFrequency().frequencySort([2, 3, 1, 3, 2]) == [1, 3, 3, 2, 2]


def test_example3():
    assert Solution1636_SortArrayByIncreasingFrequency().frequencySort([-1, 1, -6, 4, 5, -6, 1, 4, 1]) == [5, -1, 4, 4, -6, -6, 1, 1, 1]
