import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1029_two_city_scheduling/python'))

import pytest

from Solution1029_TwoCityScheduling import Solution1029_TwoCityScheduling


def test_example1():
    assert Solution1029_TwoCityScheduling().twoCitySchedCost([[10, 20], [30, 200], [400, 50], [30, 20]]) == 110


def test_example2():
    assert Solution1029_TwoCityScheduling().twoCitySchedCost([[259, 770], [448, 54], [926, 667], [184, 139], [840, 118], [577, 469]]) == 1859


def test_example3():
    assert Solution1029_TwoCityScheduling().twoCitySchedCost([[515, 563], [451, 713], [537, 709], [343, 819], [855, 779], [457, 60], [650, 359], [631, 42]]) == 3086
