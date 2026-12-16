import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1665_minimum_initial_energy_to_finish_tasks/python'))

import pytest

from Solution1665_MinimumInitialEnergyToFinishTasks_Approach1 import Solution1665_MinimumInitialEnergyToFinishTasks_Approach1


def test_example1():
    assert Solution1665_MinimumInitialEnergyToFinishTasks_Approach1().minimumEffort([[1, 2], [2, 4], [4, 8]]) == 8


def test_example2():
    assert Solution1665_MinimumInitialEnergyToFinishTasks_Approach1().minimumEffort([[1, 3], [2, 4], [10, 11], [10, 12], [8, 9]]) == 32


def test_example3():
    assert Solution1665_MinimumInitialEnergyToFinishTasks_Approach1().minimumEffort([[1, 7], [2, 8], [3, 9], [4, 10], [5, 11], [6, 12]]) == 27
