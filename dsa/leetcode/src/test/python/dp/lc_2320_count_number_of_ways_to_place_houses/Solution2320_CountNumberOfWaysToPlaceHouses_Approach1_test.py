import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2320_count_number_of_ways_to_place_houses/python'))

import pytest

from Solution2320_CountNumberOfWaysToPlaceHouses_Approach1 import Solution2320_CountNumberOfWaysToPlaceHouses_Approach1


def test_example1():
    assert Solution2320_CountNumberOfWaysToPlaceHouses_Approach1().countHousePlacements(1) == 4


def test_example2():
    assert Solution2320_CountNumberOfWaysToPlaceHouses_Approach1().countHousePlacements(2) == 9
