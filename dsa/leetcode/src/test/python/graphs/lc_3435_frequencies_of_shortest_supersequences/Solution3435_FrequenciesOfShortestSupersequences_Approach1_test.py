import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_3435_frequencies_of_shortest_supersequences/python'))

import pytest

from Solution3435_FrequenciesOfShortestSupersequences_Approach1 import Solution3435_FrequenciesOfShortestSupersequences_Approach1


def test_example1():
    assert sorted(map(repr, Solution3435_FrequenciesOfShortestSupersequences_Approach1().supersequences(['ab', 'ba']))) == sorted(map(repr, [[1, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0], [2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]]))


def test_example2():
    assert sorted(map(repr, Solution3435_FrequenciesOfShortestSupersequences_Approach1().supersequences(['aa', 'ac']))) == sorted(map(repr, [[2, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]]))


def test_example3():
    assert sorted(map(repr, Solution3435_FrequenciesOfShortestSupersequences_Approach1().supersequences(['aa', 'bb', 'cc']))) == sorted(map(repr, [[2, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]]))
