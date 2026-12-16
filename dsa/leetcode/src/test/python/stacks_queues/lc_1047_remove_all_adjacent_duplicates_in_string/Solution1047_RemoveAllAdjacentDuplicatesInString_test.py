import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1047_remove_all_adjacent_duplicates_in_string/python'))

import pytest

from Solution1047_RemoveAllAdjacentDuplicatesInString import Solution1047_RemoveAllAdjacentDuplicatesInString


def test_example1():
    assert Solution1047_RemoveAllAdjacentDuplicatesInString().removeDuplicates('abbaca') == 'ca'


def test_example2():
    assert Solution1047_RemoveAllAdjacentDuplicatesInString().removeDuplicates('azxxzy') == 'ay'
