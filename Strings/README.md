# 🔤 Strings - DSA Practice

This folder contains Java implementations of fundamental and important **String** problems, focusing on character manipulation, frequency counting, string comparison, pattern matching, and efficient problem-solving techniques.

---

## 🚀 Features

- String traversal and character manipulation
- String immutability and StringBuilder
- Character frequency counting
- Frequency Array vs HashMap
- Anagrams and character comparison
- Palindrome checking
- Two-pointer technique on strings
- Sorting-based string comparison
- Group Anagrams using frequency signatures
- Substrings and subsequences
- String reversal and rotation
- Hashing and pattern matching basics

---

## 📊 Complexity Analysis

| Problem / Technique | Time Complexity | Space Complexity |
| ------------------- | ---------------- | ---------------- |
| String Traversal | O(n) | O(1) |
| String Reversal | O(n) | O(n) |
| Palindrome Check | O(n) | O(1) |
| Character Frequency (Array) | O(n) | O(1) |
| Character Frequency (HashMap) | O(n) | O(k) |
| Anagram Check (Frequency) | O(n) | O(1) |
| Anagram Check (Sorting) | O(n log n) | O(n) |
| Duplicate Character Detection | O(n) | O(k) |
| First Non-Repeating Character | O(n) | O(k) |
| String Rotation Check | O(n) | O(n) |
| Group Anagrams | O(n × k) | O(n × k) |
| Substring Generation | O(n²) | O(n²) |
| Naive Pattern Matching | O(n × m) | O(1) |

> **Notation:**
> - `n` = Length of the string
> - `m` = Length of the pattern
> - `k` = Number of distinct characters / character range

---

## 🧠 Key Concepts Covered

### 1. String Basics

- Strings are immutable in Java.
- `String` vs `StringBuilder` vs `StringBuffer`.
- `charAt()` for character access.
- `toCharArray()` for character array conversion.
- `substring()` for extracting parts of a string.
- `equals()` vs `==` for string comparison.
- String concatenation and its performance implications.

### 2. Frequency Counting

Count occurrences once, then use those counts to answer multiple questions.

Useful for:
- Anagram detection.
- Finding duplicate characters.
- First non-repeating character.
- Character comparisons.
- Checking whether two strings contain the same characters.

**General approach:**
1. Create a frequency data structure.
2. Traverse the string and update character counts.
3. Use the frequency information to solve the problem.

### 3. Frequency Array vs HashMap

| Frequency Array | HashMap |
| ---------------- | ------- |
| Best for a known, small character range. | Best for arbitrary characters or large ranges. |
| Uses direct indexing. | Uses key-value pairs. |
| Generally faster and more memory-efficient. | More flexible. |
| Example: `int[26]` for lowercase English letters. | Example: `HashMap<Character, Integer>`. |

**Complexity:**
- Frequency Array: O(n) time, O(1) auxiliary space for a fixed character range.
- HashMap: O(n) expected time, O(k) auxiliary space for k distinct characters.

### 4. Group Anagrams — Frequency Signature

Strings with identical character frequencies belong to the same anagram group.

**Approach:**
1. Calculate the character frequency of each string.
2. Convert the frequency representation into a common key.
3. Use the key in a HashMap.
4. Group strings having the same frequency signature.

**Example:**

`["eat", "tea", "tan", "ate", "nat", "bat"]`

Result:

`[["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]`

**Complexity:**
- Time: O(n × k), where n is the number of strings and k is the average string length.
- Space: O(n × k) for storing the grouped strings and their keys.

### 5. Sorting as an Alternative

Sorting makes character comparison easier by bringing identical characters together.

**Approach:**
1. Convert the string into a character array.
2. Sort the character array.
3. Compare the sorted representations.

**Example:**

`"eat"` → `"aet"`

`"tea"` → `"aet"`

Both strings have the same sorted representation, so they are anagrams.

**Complexity:**
- Time: O(n log n) per string.
- Space: O(n) for the character array (implementation-dependent sorting auxiliary space).

> 💡 Frequency counting generally provides O(n) time, while sorting provides O(n log n) time. Prefer frequency counting when the character range is known and manageable.

### 6. Two-Pointer Technique

Useful for problems involving comparisons from both ends of a string.

Common applications:
- Palindrome checking.
- Reversing a string.
- Valid palindrome after deleting a character.
- Comparing characters while ignoring certain conditions.

### 7. Substrings vs Subsequences

- **Substring:** A contiguous sequence of characters.
- **Subsequence:** A sequence obtained by deleting zero or more characters without changing the relative order.

Example: For `"abc"`:
- Substrings: `"a"`, `"b"`, `"c"`, `"ab"`, `"bc"`, `"abc"`.
- Subsequences: `"a"`, `"b"`, `"c"`, `"ab"`, `"ac"`, `"bc"`, `"abc"`, `""`.

### 8. StringBuilder for Efficient Modification

- Java Strings are immutable.
- Repeated concatenation using `+` inside loops can create unnecessary objects.
- `StringBuilder` allows mutable string operations.
- `append()`, `reverse()`, `delete()` and `insert()` are commonly used methods.

---

## 💡 Important Problem-Solving Patterns

| Pattern | Common Applications |
| ------- | ------------------- |
| Frequency Counting | Anagrams, duplicates, character counts |
| HashMap / HashSet | Character mapping, uniqueness, grouping |
| Two Pointers | Palindromes, reversal, comparisons |
| Sorting | Anagrams, character ordering |
| Sliding Window | Longest substring, distinct characters |
| String Building | Reversal, transformation, construction |
| Hashing | Pattern matching, substring comparison |
| Prefix / Suffix | String matching and comparisons |

---

## 💾 Space Complexity Insights

- Java Strings are immutable, so modifications may create new String objects.
- `StringBuilder` helps avoid repeated intermediate String creation.
- Frequency arrays use constant space when the character range is fixed.
- HashMaps require space proportional to the number of distinct characters.
- Two-pointer approaches often require O(1) auxiliary space.
- Creating substrings, sorted copies, or result collections may require additional memory.

> 💡 Always distinguish between **input space**, **auxiliary space**, and **output space** when analyzing string problems.

> ⚠️ Be careful with repeated String concatenation inside loops, as it can increase time and memory consumption.

---

## 🎯 Java Methods to Remember

| Method | Purpose |
| ------ | ------- |
| `charAt(i)` | Access character at index |
| `length()` | Get string length |
| `toCharArray()` | Convert String to char array |
| `substring(start, end)` | Extract substring |
| `equals()` | Compare string contents |
| `compareTo()` | Lexicographical comparison |
| `indexOf()` | Find character or substring |
| `contains()` | Check substring existence |
| `split()` | Split string into parts |
| `trim()` | Remove leading/trailing whitespace |
| `String.valueOf()` | Convert values to String |
| `StringBuilder.append()` | Append characters or strings |
| `StringBuilder.reverse()` | Reverse characters |
| `StringBuilder.toString()` | Convert builder to String |

---

## 📌 Important Interview Tips

- Understand whether the problem involves a substring or subsequence.
- Check input constraints before choosing a frequency array or HashMap.
- Prefer frequency counting over sorting when possible.
- Avoid unnecessary String object creation.
- Consider case sensitivity and special characters.
- Handle empty strings and single-character strings.
- Clearly distinguish auxiliary space from output space.
- Always consider edge cases before implementing a solution.