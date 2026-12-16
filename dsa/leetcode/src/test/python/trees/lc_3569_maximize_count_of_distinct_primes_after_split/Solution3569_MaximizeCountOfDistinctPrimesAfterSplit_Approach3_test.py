import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3569_maximize_count_of_distinct_primes_after_split/python'))

import pytest

from Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3 import Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3


def test_example1():
    assert Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3().maximumCount([2, 1, 3, 1, 2], [[1, 2], [3, 3]]) == [3, 4]


def test_example2():
    assert Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3().maximumCount([2, 1, 4], [[0, 1]]) == [0]
