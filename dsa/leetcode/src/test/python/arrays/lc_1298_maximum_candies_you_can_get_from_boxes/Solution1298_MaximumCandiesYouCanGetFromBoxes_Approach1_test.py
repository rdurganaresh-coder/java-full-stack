import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1298_maximum_candies_you_can_get_from_boxes/python'))

import pytest

from Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1 import Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1


def test_example1():
    assert Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1().maxCandies([1, 0, 1, 0], [7, 5, 4, 100], [[], [], [1], []], [[1, 2], [3], [], []], [0]) == 16


def test_example2():
    assert Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1().maxCandies([1, 0, 0, 0, 0, 0], [1, 1, 1, 1, 1, 1], [[1, 2, 3, 4, 5], [], [], [], [], []], [[1, 2, 3, 4, 5], [], [], [], [], []], [0]) == 6
