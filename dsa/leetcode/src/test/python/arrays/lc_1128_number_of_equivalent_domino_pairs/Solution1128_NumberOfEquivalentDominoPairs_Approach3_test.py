import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1128_number_of_equivalent_domino_pairs/python'))

import pytest

from Solution1128_NumberOfEquivalentDominoPairs_Approach3 import Solution1128_NumberOfEquivalentDominoPairs_Approach3


def test_example1():
    assert Solution1128_NumberOfEquivalentDominoPairs_Approach3().numEquivDominoPairs([[1, 2], [2, 1], [3, 4], [5, 6]]) == 1


def test_example2():
    assert Solution1128_NumberOfEquivalentDominoPairs_Approach3().numEquivDominoPairs([[1, 2], [1, 2], [1, 1], [1, 2], [2, 2]]) == 3
