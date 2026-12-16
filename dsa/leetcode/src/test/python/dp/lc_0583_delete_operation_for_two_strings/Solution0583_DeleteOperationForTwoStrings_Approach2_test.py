import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0583_delete_operation_for_two_strings/python'))

import pytest

from Solution0583_DeleteOperationForTwoStrings_Approach2 import Solution0583_DeleteOperationForTwoStrings_Approach2


def test_example1():
    assert Solution0583_DeleteOperationForTwoStrings_Approach2().minDistance('sea', 'eat') == 2


def test_example2():
    assert Solution0583_DeleteOperationForTwoStrings_Approach2().minDistance('leetcode', 'etco') == 4
