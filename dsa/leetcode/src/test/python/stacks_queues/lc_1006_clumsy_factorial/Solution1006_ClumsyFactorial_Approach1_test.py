import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1006_clumsy_factorial/python'))

import pytest

from Solution1006_ClumsyFactorial_Approach1 import Solution1006_ClumsyFactorial_Approach1


def test_example1():
    assert Solution1006_ClumsyFactorial_Approach1().clumsy(4) == 7


def test_example2():
    assert Solution1006_ClumsyFactorial_Approach1().clumsy(10) == 12
