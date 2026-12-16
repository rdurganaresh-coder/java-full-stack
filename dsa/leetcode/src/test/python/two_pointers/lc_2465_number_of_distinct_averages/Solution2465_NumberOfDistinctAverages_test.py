import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2465_number_of_distinct_averages/python'))

import pytest

from Solution2465_NumberOfDistinctAverages import Solution2465_NumberOfDistinctAverages


def test_example1():
    assert Solution2465_NumberOfDistinctAverages().distinctAverages([4, 1, 4, 0, 3, 5]) == 2


def test_example2():
    assert Solution2465_NumberOfDistinctAverages().distinctAverages([1, 100]) == 1
