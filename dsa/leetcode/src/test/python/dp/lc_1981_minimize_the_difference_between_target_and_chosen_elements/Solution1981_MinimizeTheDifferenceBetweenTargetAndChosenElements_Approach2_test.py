import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1981_minimize_the_difference_between_target_and_chosen_elements/python'))

import pytest

from Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements_Approach2 import Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements_Approach2


def test_example1():
    assert Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements_Approach2().minimizeTheDifference([[1, 2, 3], [4, 5, 6], [7, 8, 9]], 13) == 0


def test_example2():
    assert Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements_Approach2().minimizeTheDifference([[1], [2], [3]], 100) == 94


def test_example3():
    assert Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements_Approach2().minimizeTheDifference([[1, 2, 9, 8, 7]], 6) == 1
