import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0838_push_dominoes/python'))

import pytest

from Solution0838_PushDominoes_Approach3 import Solution0838_PushDominoes_Approach3


def test_example1():
    assert Solution0838_PushDominoes_Approach3().pushDominoes('RR.L') == 'RR.L'


def test_example2():
    assert Solution0838_PushDominoes_Approach3().pushDominoes('.L.R...LR..L..') == 'LL.RR.LLRRLL..'
