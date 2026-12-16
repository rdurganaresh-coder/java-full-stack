import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1223_dice_roll_simulation/python'))

import pytest

from Solution1223_DiceRollSimulation import Solution1223_DiceRollSimulation


def test_example1():
    assert Solution1223_DiceRollSimulation().dieSimulator(2, [1, 1, 2, 2, 2, 3]) == 34


def test_example2():
    assert Solution1223_DiceRollSimulation().dieSimulator(2, [1, 1, 1, 1, 1, 1]) == 30


def test_example3():
    assert Solution1223_DiceRollSimulation().dieSimulator(3, [1, 1, 1, 2, 2, 3]) == 181
