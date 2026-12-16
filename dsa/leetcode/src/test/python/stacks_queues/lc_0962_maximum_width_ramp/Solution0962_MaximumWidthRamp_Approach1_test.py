import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0962_maximum_width_ramp/python'))

import pytest

from Solution0962_MaximumWidthRamp_Approach1 import Solution0962_MaximumWidthRamp_Approach1


def test_example1():
    assert Solution0962_MaximumWidthRamp_Approach1().maxWidthRamp([6, 0, 8, 2, 1, 5]) == 4


def test_example2():
    assert Solution0962_MaximumWidthRamp_Approach1().maxWidthRamp([9, 8, 1, 0, 1, 9, 4, 0, 4, 1]) == 7
