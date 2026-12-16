import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2222_number_of_ways_to_select_buildings/python'))

import pytest

from Solution2222_NumberOfWaysToSelectBuildings import Solution2222_NumberOfWaysToSelectBuildings


def test_example1():
    assert Solution2222_NumberOfWaysToSelectBuildings().numberOfWays('001101') == 6


def test_example2():
    assert Solution2222_NumberOfWaysToSelectBuildings().numberOfWays('11100') == 0
