# Problem: HTML Entity Parser
# Approach: 🎯 Regex Magic: One-Pass HTML Entity Parser
# Source: https://leetcode.com/problems/html-entity-parser/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import re

class Solution1410_HtmlEntityParser:
    def entityParser(self, text: str) -> str:
        entities = {
            "&quot": '"',
            "&apos": "'",
            "&amp": "&",
            "&gt": ">",
            "&lt": "<",
            "&frasl": "/"
        }

        pattern = r'&[^;&\s]+;'

        def replacer(match):
            entity = match.group(0)[:-1]  # remove trailing ';'
            return entities.get(entity, match.group(0))

        return re.sub(pattern, replacer, text)
