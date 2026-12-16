import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1103_distribute_candies_to_people/python'))

import pytest

from Solution1103_DistributeCandiesToPeople_Approach2 import Solution1103_DistributeCandiesToPeople_Approach2


def test_example1():
    assert Solution1103_DistributeCandiesToPeople_Approach2().distributeCandies(7, 4) == [1, 2, 3, 1]


def test_example2():
    assert Solution1103_DistributeCandiesToPeople_Approach2().distributeCandies(10, 3) == [5, 2, 3]
