"""
LibraryNet - Project PPT Generator (v2 - Fixed Alignments)
Populates the Y25 Project Review Template with LibraryNet project data.
Text carefully sized to fit within each template text-box without overflow.
"""

from pptx import Presentation
from pptx.util import Inches, Pt, Emu
from pptx.dml.color import RGBColor
import os

TEMPLATE = r"Y25 Project Review Template(1) (3).pptx"
OUTPUT   = r"LibraryNet_Project_Review_v2.pptx"

prs = Presentation(TEMPLATE)


def find_shape_by_text(slide, text_fragment):
    """Find first shape whose text contains text_fragment."""
    for shape in slide.shapes:
        if hasattr(shape, "text") and text_fragment in shape.text:
            return shape
    return None


def find_shape_by_name(slide, name):
    """Find shape by its name attribute."""
    for shape in slide.shapes:
        if shape.name == name:
            return shape
    return None


def clear_all_runs(shape):
    """Clear ALL runs in ALL paragraphs of a shape."""
    for para in shape.text_frame.paragraphs:
        for run in para.runs:
            run.text = ""


def set_shape_text(shape, new_text):
    """Set text of a shape, clearing all runs first, then setting runs[0]."""
    runs = shape.text_frame.paragraphs[0].runs
    for r in runs:
        r.text = ""
    runs[0].text = new_text


def set_label_value(shape, label, value):
    """Set text for a shape with label:value pattern (2 runs)."""
    runs = shape.text_frame.paragraphs[0].runs
    for r in runs:
        r.text = ""
    if len(runs) >= 1:
        runs[0].text = label
    if len(runs) >= 2:
        runs[1].text = value


# ═══════════════════════════════════════════════════════════════════
#  SLIDE 1 — Title Slide
# ═══════════════════════════════════════════════════════════════════
slide1 = prs.slides[0]

# Project Title (698pt wide, 28pt font ~ fits ~40 chars)
shape = find_shape_by_text(slide1, "Project Title")
if shape:
    set_shape_text(shape, "LibraryNet - Library Management System")

# Student entries (367pt wide, 15pt font ~ fits ~35 chars per run)
student_data = [
    ("Student 1:", " 2401234 - Sai Charan"),
    ("Student 2:", " 2401235 - Partner Name"),
    ("Student 3:", " 2401236 - Partner Name"),
    ("Student 4:", " 2401237 - Partner Name"),
]
for label, value in student_data:
    shape = find_shape_by_text(slide1, label)
    if shape:
        set_label_value(shape, label, value)

# Section (378pt wide)
shape = find_shape_by_text(slide1, "Section:")
if shape:
    set_label_value(shape, "Section:", " 1-3")

# Academic Year
shape = find_shape_by_text(slide1, "Academic Year:")
if shape:
    set_label_value(shape, "Academic Year:", " 2025-2026")

# Faculty Mentor Name
shape = find_shape_by_text(slide1, "Name of Guide")
if shape:
    shape.text_frame.paragraphs[0].runs[0].text = "Prof. Faculty Name"


# ═══════════════════════════════════════════════════════════════════
#  SLIDE 2 — Problem Statement & Objective
# ═══════════════════════════════════════════════════════════════════
slide2 = prs.slides[1]

# Problem Statement (412pt wide, 18pt font, word_wrap=True ~ 3-4 lines max)
shape = find_shape_by_text(slide2, "3-5 lines clearly describing")
if shape:
    shape.text_frame.paragraphs[0].runs[0].text = (
        "Traditional library systems use manual registers, "
        "making it hard to search, sort, and manage books. "
        "Students face delays and administrators lack analytics. "
        "A DSA-based digital system is needed."
    )

# Objectives (386pt wide, 15pt font ~ fits ~35 chars)
# These are short single-line text boxes
goal_map = {
    "Goal 1": "BST & AVL for O(log n) book CRUD",
    "Goal 2": "Graph, Sorting, Greedy & DP analytics",
    "Goal 3": "Console app with file persistence",
}
for placeholder, new_text in goal_map.items():
    shape = find_shape_by_text(slide2, placeholder)
    if shape:
        shape.text_frame.paragraphs[0].runs[0].text = new_text

# Target Users (412pt wide with 26pt left margin)
shape = find_shape_by_text(slide2, "Who benefits from this system?")
if shape:
    shape.text_frame.paragraphs[0].runs[0].text = "Students, librarians & administrators"


# ═══════════════════════════════════════════════════════════════════
#  SLIDE 3 — Technologies & Concepts Used
#  Using shape names to avoid text-collision bugs
# ═══════════════════════════════════════════════════════════════════
slide3 = prs.slides[2]

# Development Stack items (203pt wide, 15pt font)
shape = find_shape_by_name(slide3, "Google Shape;136;p15")  # Language: Java
if shape:
    set_label_value(shape, "Language:", " Java 17")

shape = find_shape_by_name(slide3, "Google Shape;137;p15")  # Platform
if shape:
    set_label_value(shape, "Platform:", " Console App")

shape = find_shape_by_name(slide3, "Google Shape;138;p15")  # IDE
if shape:
    set_label_value(shape, "IDE:", " IntelliJ / VS Code")

# Core Java Concepts column (203pt wide, 15pt font)
concept_map = {
    "Google Shape;140;p15": "OOP (Book, User, Record)",     # was: Classes & Objects
    "Google Shape;141;p15": "Generics & ArrayList<T>",       # was: Inheritance & Polymorphism
    "Google Shape;142;p15": "File I/O (Reader/Writer)",      # was: Interfaces
    "Google Shape;143;p15": "Exception Handling",            # was: Exception Handling
}
for shape_name, new_text in concept_map.items():
    shape = find_shape_by_name(slide3, shape_name)
    if shape:
        shape.text_frame.paragraphs[0].runs[0].text = new_text

# Additional Tools column (203pt wide)
tools_map = {
    "Google Shape;145;p15": "BST, AVL, Trie, Heap, Graph",  # was: Java Collections
    "Google Shape;146;p15": "Dijkstra, Sort, DP, Greedy",    # was: File I/O Streams
    "Google Shape;147;p15": "File Persistence (.txt)",       # was: Git (Version Control)
}
for shape_name, new_text in tools_map.items():
    shape = find_shape_by_name(slide3, shape_name)
    if shape:
        shape.text_frame.paragraphs[0].runs[0].text = new_text

# Clear red instruction text at bottom
for shape in slide3.shapes:
    if hasattr(shape, 'text') and "List Major Java Concepts" in shape.text:
        clear_all_runs(shape)
        break


# ═══════════════════════════════════════════════════════════════════
#  SLIDE 4 — System Architecture / Data Flow Diagram
# ═══════════════════════════════════════════════════════════════════
slide4 = prs.slides[3]

# Data flow items (393pt wide, 15pt font ~ 35 chars)
data_flow = [
    ("User Input",        "ConsoleUI reads user choice"),
    ("Service Layer",     "Book/User/Borrow Services"),
    ("Business Logic",    "BST, AVL, Trie, Graph, Sort, DP"),
    ("File I/",           "FileHandler: books/users/borrow.txt"),
    ("Report Generation", "AdminService generates reports"),
]
for old_text, new_text in data_flow:
    shape = find_shape_by_text(slide4, old_text)
    if shape:
        runs = shape.text_frame.paragraphs[0].runs
        for r in runs:
            r.text = ""
        runs[0].text = new_text

# Clear red instruction
shape = find_shape_by_text(slide4, "Draw the System Architecture")
if shape:
    clear_all_runs(shape)


# ═══════════════════════════════════════════════════════════════════
#  SLIDE 5 — Class Design
# ═══════════════════════════════════════════════════════════════════
slide5 = prs.slides[4]

# Major Classes (341pt wide, 15pt font ~ 30 chars value)
classes = [
    ("Class 1:", " Book - id, title, author, category"),
    ("Class 2:", " User - id, name, email, role"),
    ("Class 3:", " BorrowRecord - userId, bookId"),
    ("Utility Class:", " FileHandler - file read/write"),
]
for label, value in classes:
    shape = find_shape_by_text(slide5, label)
    if shape:
        set_label_value(shape, label, value)

# Interfaces & Patterns (341pt wide)
patterns = [
    ("Interface 1:", " SearchService (Trie search)"),
    ("Abstract Class:", " GraphService (BFS/DFS/Dijkstra)"),
    ("Design Pattern:", " Service-Layer (MVC-like)"),
    ("Usage:", " UI -> Services -> DSA -> Files"),
]
for label, value in patterns:
    shape = find_shape_by_text(slide5, label)
    if shape:
        set_label_value(shape, label, value)

# Clear red instruction
shape = find_shape_by_text(slide5, "Draw the Class")
if shape:
    clear_all_runs(shape)


# ═══════════════════════════════════════════════════════════════════
#  SLIDE 6 — CLI / Menu Flow
# ═══════════════════════════════════════════════════════════════════
slide6 = prs.slides[5]

# Flow step labels (these are SMALL center-aligned boxes: 60-96pt wide)
# Keep text SHORT to fit
flow_steps = {
    "Start Program": "Run Main",
    "Choose Menu":   "Login/Signup",
    "Enter Input":   "Select Task",
    "Process":       "DSA Logic",
    "Output/Save":   "Output/Save",
}
for old_text, new_text in flow_steps.items():
    shape = find_shape_by_text(slide6, old_text)
    if shape:
        shape.text_frame.paragraphs[0].runs[0].text = new_text

# Description (833pt wide, 15pt center-aligned ~ 70 chars)
shape = find_shape_by_text(slide6, "The user navigates through")
if shape:
    shape.text_frame.paragraphs[0].runs[0].text = (
        "Main.java starts ConsoleUI. User logs in, selects an operation, "
        "DSA modules process data, results are displayed and saved to files."
    )

# Clear red instruction
shape = find_shape_by_text(slide6, "Draw the CLI")
if shape:
    clear_all_runs(shape)


# ═══════════════════════════════════════════════════════════════════
#  SLIDE 7 — Next Steps & Deadlines (Table)
# ═══════════════════════════════════════════════════════════════════
slide7 = prs.slides[6]

table_shape = None
for shape in slide7.shapes:
    if shape.has_table:
        table_shape = shape
        break

if table_shape:
    table = table_shape.table
    # Table is 6 rows x 2 columns
    table_data = [
        ["Task / Milestone", "Timeline"],
        ["Project Setup, Models & File I/O", "Week 1-2"],
        ["BST, AVL Tree & Trie Search", "Week 3-4"],
        ["Graph (BFS/DFS/Dijkstra) & Sorting", "Week 5"],
        ["Greedy/DP (Knapsack, LIS)", "Week 6"],
        ["Analytics, Report & Testing", "Week 7"],
    ]

    rows = len(table.rows)
    cols = len(table.columns)

    for r in range(min(rows, len(table_data))):
        for c in range(min(cols, len(table_data[r]))):
            cell = table.cell(r, c)
            for para in cell.text_frame.paragraphs:
                for run in para.runs:
                    run.text = ""
            if cell.text_frame.paragraphs[0].runs:
                cell.text_frame.paragraphs[0].runs[0].text = table_data[r][c]
            else:
                cell.text_frame.paragraphs[0].text = table_data[r][c]


# ═══════════════════════════════════════════════════════════════════
#  SAVE
# ═══════════════════════════════════════════════════════════════════
prs.save(OUTPUT)
print("PPT saved successfully: " + os.path.abspath(OUTPUT))
print("Slides: " + str(len(prs.slides)))
print("All text sized to fit within template boxes.")
