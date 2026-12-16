import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1320_minimum_distance_to_type_a_word_using_two_fingers/python'))

import pytest

from Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach1 import Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach1


def test_example1():
    assert Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach1().minimumDistance('CAKE') == 3


def test_example2():
    assert Solution1320_MinimumDistanceToTypeAWordUsingTwoFingers_Approach1().minimumDistance('HAPPY') == 6
