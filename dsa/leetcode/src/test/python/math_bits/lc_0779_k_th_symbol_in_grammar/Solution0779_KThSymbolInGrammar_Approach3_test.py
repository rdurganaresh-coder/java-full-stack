import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0779_k_th_symbol_in_grammar/python'))

import pytest

from Solution0779_KThSymbolInGrammar_Approach3 import Solution0779_KThSymbolInGrammar_Approach3


def test_example1():
    assert Solution0779_KThSymbolInGrammar_Approach3().kthGrammar(1, 1) == 0


def test_example2():
    assert Solution0779_KThSymbolInGrammar_Approach3().kthGrammar(2, 1) == 0


def test_example3():
    assert Solution0779_KThSymbolInGrammar_Approach3().kthGrammar(2, 2) == 1
