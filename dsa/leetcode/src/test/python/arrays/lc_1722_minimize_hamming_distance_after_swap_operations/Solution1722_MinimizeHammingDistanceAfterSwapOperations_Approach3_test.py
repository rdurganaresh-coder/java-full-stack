import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1722_minimize_hamming_distance_after_swap_operations/python'))

import pytest

from Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach3 import Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach3


def test_example1():
    assert Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach3().minimumHammingDistance([1, 2, 3, 4], [2, 1, 4, 5], [[0, 1], [2, 3]]) == 1


def test_example2():
    assert Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach3().minimumHammingDistance([1, 2, 3, 4], [1, 3, 2, 4], []) == 2


def test_example3():
    assert Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach3().minimumHammingDistance([5, 1, 2, 4, 3], [1, 5, 4, 2, 3], [[0, 4], [4, 2], [1, 3], [1, 4]]) == 0
