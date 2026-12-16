import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0640_solve_the_equation/python'))

import pytest

from Solution0640_SolveTheEquation_Approach2 import Solution0640_SolveTheEquation_Approach2


def test_example1():
    assert Solution0640_SolveTheEquation_Approach2().solveEquation('x+5-3+x=6+x-2') == 'x=2'


def test_example2():
    assert Solution0640_SolveTheEquation_Approach2().solveEquation('x=x') == 'Infinite solutions'


def test_example3():
    assert Solution0640_SolveTheEquation_Approach2().solveEquation('2x=x') == 'x=0'
