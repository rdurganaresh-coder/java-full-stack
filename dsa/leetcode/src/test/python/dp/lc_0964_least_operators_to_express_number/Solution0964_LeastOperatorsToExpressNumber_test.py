import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0964_least_operators_to_express_number/python'))

import pytest

from Solution0964_LeastOperatorsToExpressNumber import Solution0964_LeastOperatorsToExpressNumber


def test_example1():
    assert Solution0964_LeastOperatorsToExpressNumber().leastOpsExpressTarget(3, 19) == 5


def test_example2():
    assert Solution0964_LeastOperatorsToExpressNumber().leastOpsExpressTarget(5, 501) == 8


def test_example3():
    assert Solution0964_LeastOperatorsToExpressNumber().leastOpsExpressTarget(100, 100000000) == 3
