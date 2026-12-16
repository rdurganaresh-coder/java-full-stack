import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2337_move_pieces_to_obtain_a_string/python'))

import pytest

from Solution2337_MovePiecesToObtainAString_Approach3 import Solution2337_MovePiecesToObtainAString_Approach3


def test_example1():
    assert Solution2337_MovePiecesToObtainAString_Approach3().canChange('_L__R__R_', 'L______RR') == True


def test_example2():
    assert Solution2337_MovePiecesToObtainAString_Approach3().canChange('R_L_', '__LR') == False


def test_example3():
    assert Solution2337_MovePiecesToObtainAString_Approach3().canChange('_R', 'R_') == False
