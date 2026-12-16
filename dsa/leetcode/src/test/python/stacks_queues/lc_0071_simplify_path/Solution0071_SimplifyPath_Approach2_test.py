import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0071_simplify_path/python'))

import pytest

from Solution0071_SimplifyPath_Approach2 import Solution0071_SimplifyPath_Approach2


def test_example1():
    assert Solution0071_SimplifyPath_Approach2().simplifyPath('/home/') == '/home'


def test_example2():
    assert Solution0071_SimplifyPath_Approach2().simplifyPath('/home//foo/') == '/home/foo'


def test_example3():
    assert Solution0071_SimplifyPath_Approach2().simplifyPath('/home/user/Documents/../Pictures') == '/home/user/Pictures'


def test_example4():
    assert Solution0071_SimplifyPath_Approach2().simplifyPath('/../') == '/'


def test_example5():
    assert Solution0071_SimplifyPath_Approach2().simplifyPath('/.../a/../b/c/../d/./') == '/.../b/d'
