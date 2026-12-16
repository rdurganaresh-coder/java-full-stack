import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2813_maximum_elegance_of_a_k_length_subsequence/python'))

import pytest

from Solution2813_MaximumEleganceOfAKLengthSubsequence import Solution2813_MaximumEleganceOfAKLengthSubsequence


def test_example1():
    assert Solution2813_MaximumEleganceOfAKLengthSubsequence().findMaximumElegance([[3, 2], [5, 1], [10, 1]], 2) == 17


def test_example2():
    assert Solution2813_MaximumEleganceOfAKLengthSubsequence().findMaximumElegance([[3, 1], [3, 1], [2, 2], [5, 3]], 3) == 19


def test_example3():
    assert Solution2813_MaximumEleganceOfAKLengthSubsequence().findMaximumElegance([[1, 1], [2, 1], [3, 1]], 3) == 7
