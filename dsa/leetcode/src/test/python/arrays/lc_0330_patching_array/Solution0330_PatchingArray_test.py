import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0330_patching_array/python'))

import pytest

from Solution0330_PatchingArray import Solution0330_PatchingArray


def test_example1():
    assert Solution0330_PatchingArray().minPatches([1, 3], 6) == 1


def test_example2():
    assert Solution0330_PatchingArray().minPatches([1, 5, 10], 20) == 2


def test_example3():
    assert Solution0330_PatchingArray().minPatches([1, 2, 2], 5) == 0
