import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3147_taking_maximum_energy_from_the_mystic_dungeon/python'))

import pytest

from Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach3 import Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach3


def test_example1():
    assert Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach3().maximumEnergy([5, 2, -10, -5, 1], 3) == 3


def test_example2():
    assert Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach3().maximumEnergy([-2, -3, -1], 2) == -1
