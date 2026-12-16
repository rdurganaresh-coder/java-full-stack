import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0726_number_of_atoms/python'))

import pytest

from Solution0726_NumberOfAtoms_Approach2 import Solution0726_NumberOfAtoms_Approach2


def test_example1():
    assert Solution0726_NumberOfAtoms_Approach2().countOfAtoms('H2O') == 'H2O'


def test_example2():
    assert Solution0726_NumberOfAtoms_Approach2().countOfAtoms('Mg(OH)2') == 'H2MgO2'


def test_example3():
    assert Solution0726_NumberOfAtoms_Approach2().countOfAtoms('K4(ON(SO3)2)2') == 'K4N2O14S4'
