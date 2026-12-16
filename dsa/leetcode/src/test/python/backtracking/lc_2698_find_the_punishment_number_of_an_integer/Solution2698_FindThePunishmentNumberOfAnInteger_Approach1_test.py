import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_2698_find_the_punishment_number_of_an_integer/python'))

import pytest

from Solution2698_FindThePunishmentNumberOfAnInteger_Approach1 import Solution2698_FindThePunishmentNumberOfAnInteger_Approach1


def test_example1():
    assert Solution2698_FindThePunishmentNumberOfAnInteger_Approach1().punishmentNumber(10) == 182


def test_example2():
    assert Solution2698_FindThePunishmentNumberOfAnInteger_Approach1().punishmentNumber(37) == 1478
