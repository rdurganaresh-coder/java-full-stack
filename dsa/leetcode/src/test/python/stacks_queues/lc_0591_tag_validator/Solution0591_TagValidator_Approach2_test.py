import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0591_tag_validator/python'))

import pytest

from Solution0591_TagValidator_Approach2 import Solution0591_TagValidator_Approach2


def test_example1():
    assert Solution0591_TagValidator_Approach2().isValid('<DIV>This is the first line <![CDATA[<div>]]></DIV>') == True


def test_example2():
    assert Solution0591_TagValidator_Approach2().isValid('<DIV>>>  ![cdata[]] <![CDATA[<div>]>]]>]]>>]</DIV>') == True


def test_example3():
    assert Solution0591_TagValidator_Approach2().isValid('<A>  <B> </A>   </B>') == False
