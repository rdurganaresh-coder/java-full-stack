import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1383_maximum_performance_of_a_team/python'))

import pytest

from Solution1383_MaximumPerformanceOfATeam_Approach1 import Solution1383_MaximumPerformanceOfATeam_Approach1


def test_example1():
    assert Solution1383_MaximumPerformanceOfATeam_Approach1().maxPerformance(6, [2, 10, 3, 1, 5, 8], [5, 4, 3, 9, 7, 2], 2) == 60


def test_example2():
    assert Solution1383_MaximumPerformanceOfATeam_Approach1().maxPerformance(6, [2, 10, 3, 1, 5, 8], [5, 4, 3, 9, 7, 2], 3) == 68


def test_example3():
    assert Solution1383_MaximumPerformanceOfATeam_Approach1().maxPerformance(6, [2, 10, 3, 1, 5, 8], [5, 4, 3, 9, 7, 2], 4) == 72
