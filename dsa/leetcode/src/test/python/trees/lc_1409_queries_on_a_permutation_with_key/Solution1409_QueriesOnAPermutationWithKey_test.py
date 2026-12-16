import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1409_queries_on_a_permutation_with_key/python'))

import pytest

from Solution1409_QueriesOnAPermutationWithKey import Solution1409_QueriesOnAPermutationWithKey


def test_example1():
    assert Solution1409_QueriesOnAPermutationWithKey().processQueries([3, 1, 2, 1], 5) == [2, 1, 2, 1]


def test_example2():
    assert Solution1409_QueriesOnAPermutationWithKey().processQueries([4, 1, 2, 2], 4) == [3, 1, 2, 0]


def test_example3():
    assert Solution1409_QueriesOnAPermutationWithKey().processQueries([7, 5, 5, 8, 3], 8) == [6, 5, 0, 7, 5]
