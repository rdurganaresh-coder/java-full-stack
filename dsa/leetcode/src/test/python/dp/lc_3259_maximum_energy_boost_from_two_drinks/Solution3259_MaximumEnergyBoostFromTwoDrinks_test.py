import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3259_maximum_energy_boost_from_two_drinks/python'))

import pytest

from Solution3259_MaximumEnergyBoostFromTwoDrinks import Solution3259_MaximumEnergyBoostFromTwoDrinks


def test_example1():
    assert Solution3259_MaximumEnergyBoostFromTwoDrinks().maxEnergyBoost([1, 3, 1], [3, 1, 1]) == 5


def test_example2():
    assert Solution3259_MaximumEnergyBoostFromTwoDrinks().maxEnergyBoost([4, 1, 1], [1, 1, 3]) == 7
