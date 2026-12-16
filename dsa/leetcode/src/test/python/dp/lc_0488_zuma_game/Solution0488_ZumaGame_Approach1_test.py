import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0488_zuma_game/python'))

import pytest

from Solution0488_ZumaGame_Approach1 import Solution0488_ZumaGame_Approach1


def test_example1():
    assert Solution0488_ZumaGame_Approach1().findMinStep('WRRBBW', 'RB') == -1


def test_example2():
    assert Solution0488_ZumaGame_Approach1().findMinStep('WWRRBBWW', 'WRBRW') == 2


def test_example3():
    assert Solution0488_ZumaGame_Approach1().findMinStep('G', 'GGGGG') == 2
