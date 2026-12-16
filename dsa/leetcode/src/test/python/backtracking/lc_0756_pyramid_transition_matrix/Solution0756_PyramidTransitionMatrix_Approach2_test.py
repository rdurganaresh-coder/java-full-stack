import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0756_pyramid_transition_matrix/python'))

import pytest

from Solution0756_PyramidTransitionMatrix_Approach2 import Solution0756_PyramidTransitionMatrix_Approach2


def test_example1():
    assert Solution0756_PyramidTransitionMatrix_Approach2().pyramidTransition('BCD', ['BCC', 'CDE', 'CEA', 'FFF']) == True


def test_example2():
    assert Solution0756_PyramidTransitionMatrix_Approach2().pyramidTransition('AAAA', ['AAB', 'AAC', 'BCD', 'BBE', 'DEF']) == False
