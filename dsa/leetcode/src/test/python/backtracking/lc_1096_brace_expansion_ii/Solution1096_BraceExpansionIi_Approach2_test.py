import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_1096_brace_expansion_ii/python'))

import pytest

from Solution1096_BraceExpansionIi_Approach2 import Solution1096_BraceExpansionIi_Approach2


def test_example1():
    assert Solution1096_BraceExpansionIi_Approach2().braceExpansionII('{a,b}{c,{d,e}}') == ['ac', 'ad', 'ae', 'bc', 'bd', 'be']


def test_example2():
    assert Solution1096_BraceExpansionIi_Approach2().braceExpansionII('{{a,z},a{b,c},{ab,z}}') == ['a', 'ab', 'ac', 'z']
