import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1125_smallest_sufficient_team/python'))

import pytest

from Solution1125_SmallestSufficientTeam_Approach1 import Solution1125_SmallestSufficientTeam_Approach1


def test_example1():
    assert sorted(map(repr, Solution1125_SmallestSufficientTeam_Approach1().smallestSufficientTeam(['java', 'nodejs', 'reactjs'], [['java'], ['nodejs'], ['nodejs', 'reactjs']]))) == sorted(map(repr, [0, 2]))


def test_example2():
    assert sorted(map(repr, Solution1125_SmallestSufficientTeam_Approach1().smallestSufficientTeam(['algorithms', 'math', 'java', 'reactjs', 'csharp', 'aws'], [['algorithms', 'math', 'java'], ['algorithms', 'math', 'reactjs'], ['java', 'csharp', 'aws'], ['reactjs', 'csharp'], ['csharp', 'math'], ['aws', 'java']]))) == sorted(map(repr, [1, 2]))
