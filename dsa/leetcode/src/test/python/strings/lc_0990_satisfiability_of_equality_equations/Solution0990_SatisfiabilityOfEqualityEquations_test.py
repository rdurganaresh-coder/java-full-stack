import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0990_satisfiability_of_equality_equations/python'))

import pytest

from Solution0990_SatisfiabilityOfEqualityEquations import Solution0990_SatisfiabilityOfEqualityEquations


def test_example1():
    assert Solution0990_SatisfiabilityOfEqualityEquations().equationsPossible(['a==b', 'b!=a']) == False


def test_example2():
    assert Solution0990_SatisfiabilityOfEqualityEquations().equationsPossible(['b==a', 'a==b']) == True
