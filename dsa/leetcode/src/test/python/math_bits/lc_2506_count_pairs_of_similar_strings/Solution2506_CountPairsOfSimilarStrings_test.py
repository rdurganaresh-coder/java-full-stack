import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2506_count_pairs_of_similar_strings/python'))

import pytest

from Solution2506_CountPairsOfSimilarStrings import Solution2506_CountPairsOfSimilarStrings


def test_example1():
    assert Solution2506_CountPairsOfSimilarStrings().similarPairs(['aba', 'aabb', 'abcd', 'bac', 'aabc']) == 2


def test_example2():
    assert Solution2506_CountPairsOfSimilarStrings().similarPairs(['aabb', 'ab', 'ba']) == 3


def test_example3():
    assert Solution2506_CountPairsOfSimilarStrings().similarPairs(['nba', 'cba', 'dba']) == 0
