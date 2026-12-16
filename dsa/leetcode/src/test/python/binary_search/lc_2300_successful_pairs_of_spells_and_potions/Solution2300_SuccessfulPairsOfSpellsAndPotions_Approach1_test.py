import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2300_successful_pairs_of_spells_and_potions/python'))

import pytest

from Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach1 import Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach1


def test_example1():
    assert Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach1().successfulPairs([5, 1, 3], [1, 2, 3, 4, 5], 7) == [4, 0, 3]


def test_example2():
    assert Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach1().successfulPairs([3, 1, 2], [8, 5, 8], 16) == [2, 0, 2]
