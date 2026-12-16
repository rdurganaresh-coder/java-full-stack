import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_3049_earliest_second_to_mark_indices_ii/python'))

import pytest

from Solution3049_EarliestSecondToMarkIndicesIi import Solution3049_EarliestSecondToMarkIndicesIi


def test_example1():
    assert Solution3049_EarliestSecondToMarkIndicesIi().earliestSecondToMarkIndices([3, 2, 3], [1, 3, 2, 2, 2, 2, 3]) == 6


def test_example2():
    assert Solution3049_EarliestSecondToMarkIndicesIi().earliestSecondToMarkIndices([0, 0, 1, 2], [1, 2, 1, 2, 1, 2, 1, 2]) == 7


def test_example3():
    assert Solution3049_EarliestSecondToMarkIndicesIi().earliestSecondToMarkIndices([1, 2, 3], [1, 2, 3]) == -1
