import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1410_html_entity_parser/python'))

import pytest

from Solution1410_HtmlEntityParser import Solution1410_HtmlEntityParser


def test_example1():
    assert Solution1410_HtmlEntityParser().entityParser('&amp; is an HTML entity but &ambassador; is not.') == '& is an HTML entity but &ambassador; is not.'


def test_example2():
    assert Solution1410_HtmlEntityParser().entityParser('and I quote: &quot;...&quot;') == 'and I quote: "..."'
