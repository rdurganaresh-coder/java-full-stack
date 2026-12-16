import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_3561_resulting_string_after_adjacent_removals/python'))

import pytest

from Solution3561_ResultingStringAfterAdjacentRemovals_Approach2 import Solution3561_ResultingStringAfterAdjacentRemovals_Approach2


def test_example1():
    assert Solution3561_ResultingStringAfterAdjacentRemovals_Approach2().resultingString('abc') == 'c'


def test_example2():
    assert Solution3561_ResultingStringAfterAdjacentRemovals_Approach2().resultingString('adcb') == ''


def test_example3():
    assert Solution3561_ResultingStringAfterAdjacentRemovals_Approach2().resultingString('zadb') == 'db'
