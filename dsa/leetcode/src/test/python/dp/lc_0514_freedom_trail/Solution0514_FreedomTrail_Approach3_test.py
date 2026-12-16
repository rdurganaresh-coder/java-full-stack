import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0514_freedom_trail/python'))

import pytest

from Solution0514_FreedomTrail_Approach3 import Solution0514_FreedomTrail_Approach3


def test_example1():
    assert Solution0514_FreedomTrail_Approach3().findRotateSteps('godding', 'gd') == 4


def test_example2():
    assert Solution0514_FreedomTrail_Approach3().findRotateSteps('godding', 'godding') == 13
