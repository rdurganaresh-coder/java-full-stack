import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1014_best_sightseeing_pair/python'))

import pytest

from Solution1014_BestSightseeingPair_Approach2 import Solution1014_BestSightseeingPair_Approach2


def test_example1():
    assert Solution1014_BestSightseeingPair_Approach2().maxScoreSightseeingPair([8, 1, 5, 2, 6]) == 11


def test_example2():
    assert Solution1014_BestSightseeingPair_Approach2().maxScoreSightseeingPair([1, 2]) == 2
