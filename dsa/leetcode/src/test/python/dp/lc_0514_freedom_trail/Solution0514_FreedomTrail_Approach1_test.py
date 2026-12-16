import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0514_freedom_trail/python'))

import pytest

from Solution0514_FreedomTrail_Approach1 import Solution0514_FreedomTrail_Approach1


def test_example1():
    assert Solution0514_FreedomTrail_Approach1().findRotateSteps('godding', 'gd') == 4


def test_example2():
    assert Solution0514_FreedomTrail_Approach1().findRotateSteps('godding', 'godding') == 13
