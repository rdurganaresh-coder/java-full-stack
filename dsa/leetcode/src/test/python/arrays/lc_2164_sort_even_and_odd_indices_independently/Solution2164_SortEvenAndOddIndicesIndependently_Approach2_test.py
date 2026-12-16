import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2164_sort_even_and_odd_indices_independently/python'))

import pytest

from Solution2164_SortEvenAndOddIndicesIndependently_Approach2 import Solution2164_SortEvenAndOddIndicesIndependently_Approach2


def test_example1():
    assert Solution2164_SortEvenAndOddIndicesIndependently_Approach2().sortEvenOdd([4, 1, 2, 3]) == [2, 3, 4, 1]


def test_example2():
    assert Solution2164_SortEvenAndOddIndicesIndependently_Approach2().sortEvenOdd([2, 1]) == [2, 1]
