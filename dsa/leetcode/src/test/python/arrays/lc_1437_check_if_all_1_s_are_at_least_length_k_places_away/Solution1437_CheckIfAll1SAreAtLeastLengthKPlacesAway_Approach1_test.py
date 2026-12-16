import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1437_check_if_all_1_s_are_at_least_length_k_places_away/python'))

import pytest

from Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1 import Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1


def test_example1():
    assert Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1().kLengthApart([1, 0, 0, 0, 1, 0, 0, 1], 2) == True


def test_example2():
    assert Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1().kLengthApart([1, 0, 0, 1, 0, 1], 2) == False
