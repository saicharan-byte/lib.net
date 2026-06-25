"""
LibraryNet - PPT Generator (From Scratch, No Template)
Creates a professional 8-slide presentation.
"""
from pptx import Presentation
from pptx.util import Inches, Pt, Emu
from pptx.dml.color import RGBColor
from pptx.enum.text import PP_ALIGN, MSO_ANCHOR
from pptx.enum.shapes import MSO_SHAPE
import os

prs = Presentation()
prs.slide_width = Inches(13.333)
prs.slide_height = Inches(7.5)

# === Color Palette ===
NAVY = RGBColor(0x00, 0x33, 0x66)
DARK_BG = RGBColor(0x0A, 0x1A, 0x2E)
GOLD = RGBColor(0xD4, 0xAF, 0x37)
WHITE = RGBColor(0xFF, 0xFF, 0xFF)
LIGHT = RGBColor(0xE8, 0xEC, 0xF1)
ACCENT = RGBColor(0x1E, 0x88, 0xE5)
DARK_CARD = RGBColor(0x12, 0x2A, 0x45)
GREEN = RGBColor(0x4C, 0xAF, 0x50)


def add_bg(slide, color=DARK_BG):
    bg = slide.background
    fill = bg.fill
    fill.solid()
    fill.fore_color.rgb = color


def add_rect(slide, left, top, w, h, color, alpha=None):
    shape = slide.shapes.add_shape(MSO_SHAPE.ROUNDED_RECTANGLE, left, top, w, h)
    shape.fill.solid()
    shape.fill.fore_color.rgb = color
    shape.line.fill.background()
    shape.shadow.inherit = False
    return shape


def add_line(slide, left, top, w):
    shape = slide.shapes.add_shape(MSO_SHAPE.RECTANGLE, left, top, w, Pt(3))
    shape.fill.solid()
    shape.fill.fore_color.rgb = GOLD
    shape.line.fill.background()
    return shape


def add_text(slide, left, top, w, h, text, size=18, color=WHITE, bold=False, align=PP_ALIGN.LEFT):
    txBox = slide.shapes.add_textbox(left, top, w, h)
    tf = txBox.text_frame
    tf.word_wrap = True
    p = tf.paragraphs[0]
    p.alignment = align
    run = p.add_run()
    run.text = text
    run.font.size = Pt(size)
    run.font.color.rgb = color
    run.font.bold = bold
    run.font.name = "Calibri"
    return txBox


def add_bullet_list(slide, left, top, w, h, items, size=16, color=WHITE):
    txBox = slide.shapes.add_textbox(left, top, w, h)
    tf = txBox.text_frame
    tf.word_wrap = True
    for i, item in enumerate(items):
        if i == 0:
            p = tf.paragraphs[0]
        else:
            p = tf.add_paragraph()
        p.space_after = Pt(6)
        p.alignment = PP_ALIGN.LEFT
        run = p.add_run()
        run.text = "\u2022  " + item
        run.font.size = Pt(size)
        run.font.color.rgb = color
        run.font.name = "Calibri"
    return txBox


def add_card(slide, left, top, w, h, title, items, title_color=GOLD):
    add_rect(slide, left, top, w, h, DARK_CARD)
    add_text(slide, left + Inches(0.2), top + Inches(0.15), w - Inches(0.4), Inches(0.4),
             title, size=18, color=title_color, bold=True)
    add_line(slide, left + Inches(0.2), top + Inches(0.55), w - Inches(0.4))
    add_bullet_list(slide, left + Inches(0.2), top + Inches(0.7), w - Inches(0.4),
                    h - Inches(0.9), items, size=14, color=LIGHT)


# ════════════════════════════════════════════════════════════════
#  SLIDE 1 — Title
# ════════════════════════════════════════════════════════════════
s = prs.slides.add_slide(prs.slide_layouts[6])  # blank
add_bg(s)
add_rect(s, Inches(0), Inches(0), Inches(13.333), Inches(0.08), GOLD)
add_rect(s, Inches(0), Inches(7.42), Inches(13.333), Inches(0.08), GOLD)

add_text(s, Inches(1), Inches(1.5), Inches(11), Inches(1),
         "LibraryNet", size=54, color=WHITE, bold=True, align=PP_ALIGN.CENTER)
add_text(s, Inches(1), Inches(2.5), Inches(11), Inches(0.6),
         "Library Management System", size=28, color=GOLD, bold=False, align=PP_ALIGN.CENTER)
add_line(s, Inches(4.5), Inches(3.2), Inches(4))
add_text(s, Inches(1), Inches(3.5), Inches(11), Inches(0.5),
         "A Java Console Application with Advanced DSA Integration",
         size=18, color=LIGHT, align=PP_ALIGN.CENTER)

add_text(s, Inches(1), Inches(4.5), Inches(5), Inches(1.5),
         "Team Members\nStudent 1: 2401234 - Sai Charan\nStudent 2: 2401235 - Partner Name\n"
         "Student 3: 2401236 - Partner Name\nStudent 4: 2401237 - Partner Name",
         size=14, color=LIGHT, align=PP_ALIGN.LEFT)

add_text(s, Inches(7.5), Inches(4.5), Inches(5), Inches(1.5),
         "Section: 1-3\nAcademic Year: 2025-2026\n\nFaculty Mentor\nProf. Faculty Name",
         size=14, color=LIGHT, align=PP_ALIGN.LEFT)


# ════════════════════════════════════════════════════════════════
#  SLIDE 2 — Problem Statement & Objectives
# ════════════════════════════════════════════════════════════════
s = prs.slides.add_slide(prs.slide_layouts[6])
add_bg(s)
add_rect(s, Inches(0), Inches(0), Inches(13.333), Inches(1.1), NAVY)
add_text(s, Inches(0.6), Inches(0.25), Inches(12), Inches(0.7),
         "Problem Statement & Objectives", size=36, color=WHITE, bold=True)
add_line(s, Inches(0.6), Inches(1.0), Inches(5))

add_card(s, Inches(0.5), Inches(1.5), Inches(5.8), Inches(3),
         "Problem Statement", [
             "Manual library systems cause delays in book search & tracking",
             "No efficient data structure for fast lookups and sorting",
             "Lack of analytics and reporting for library administrators",
             "Students face difficulty finding available books quickly",
         ])

add_card(s, Inches(7), Inches(1.5), Inches(5.8), Inches(3),
         "Objectives", [
             "Implement BST & AVL Tree for O(log n) book CRUD operations",
             "Trie-based prefix search for instant book discovery",
             "Graph algorithms (BFS, DFS, Dijkstra) for book recommendations",
             "Greedy & DP algorithms for optimal book allocation",
             "File-based persistence with report generation",
         ])

add_card(s, Inches(0.5), Inches(4.8), Inches(12.3), Inches(1.8),
         "Target Users", [
             "University Students - search, borrow, return books efficiently",
             "Librarians - manage book inventory with analytics dashboards",
             "Administrators - generate reports, manage users, view system-wide statistics",
         ])


# ════════════════════════════════════════════════════════════════
#  SLIDE 3 — Technologies & Concepts
# ════════════════════════════════════════════════════════════════
s = prs.slides.add_slide(prs.slide_layouts[6])
add_bg(s)
add_rect(s, Inches(0), Inches(0), Inches(13.333), Inches(1.1), NAVY)
add_text(s, Inches(0.6), Inches(0.25), Inches(12), Inches(0.7),
         "Technologies & Concepts Used", size=36, color=WHITE, bold=True)
add_line(s, Inches(0.6), Inches(1.0), Inches(5))

add_card(s, Inches(0.5), Inches(1.5), Inches(3.8), Inches(5.2),
         "Development Stack", [
             "Language: Java 17",
             "Platform: Console Application",
             "IDE: IntelliJ IDEA / VS Code",
             "Build: javac (manual compilation)",
             "Data: File-based (.txt storage)",
         ])

add_card(s, Inches(4.7), Inches(1.5), Inches(3.8), Inches(5.2),
         "Core Java Concepts", [
             "OOP: Classes, Objects, Encapsulation",
             "Generics & ArrayList<T>",
             "File I/O (BufferedReader/Writer)",
             "Exception Handling",
             "Scanner for user input",
         ])

add_card(s, Inches(8.9), Inches(1.5), Inches(3.9), Inches(5.2),
         "DSA & Algorithms", [
             "BST & AVL Tree (balanced search)",
             "Trie (prefix-based search)",
             "MaxHeap (priority queue)",
             "Graph (BFS, DFS, Dijkstra)",
             "Sorting (Merge, Quick, Bubble)",
             "Greedy & Dynamic Programming",
         ])


# ════════════════════════════════════════════════════════════════
#  SLIDE 4 — System Architecture
# ════════════════════════════════════════════════════════════════
s = prs.slides.add_slide(prs.slide_layouts[6])
add_bg(s)
add_rect(s, Inches(0), Inches(0), Inches(13.333), Inches(1.1), NAVY)
add_text(s, Inches(0.6), Inches(0.25), Inches(12), Inches(0.7),
         "System Architecture & Data Flow", size=36, color=WHITE, bold=True)
add_line(s, Inches(0.6), Inches(1.0), Inches(5))

layers = [
    ("UI Layer", "ConsoleUI.java", ACCENT),
    ("Service Layer", "BookService, UserService, BorrowService,\nSearchService, AnalyticsService, AdminService", RGBColor(0x26, 0xA6, 0x9A)),
    ("DSA Layer", "BST, AVL, Trie, MaxHeap, Graph,\nSortingAlgorithms, GreedyDP", RGBColor(0xAB, 0x47, 0xBC)),
    ("Data Layer", "FileHandler: books.txt, users.txt, borrow.txt", RGBColor(0xEF, 0x6C, 0x00)),
]

y = Inches(1.5)
for label, desc, color in layers:
    add_rect(s, Inches(1.5), y, Inches(10), Inches(1.1), color)
    add_text(s, Inches(1.8), y + Inches(0.05), Inches(3), Inches(0.4),
             label, size=20, color=WHITE, bold=True)
    add_text(s, Inches(1.8), y + Inches(0.45), Inches(9), Inches(0.55),
             desc, size=14, color=RGBColor(0xFF, 0xFF, 0xE0))
    # Arrow between layers
    if label != "Data Layer":
        add_text(s, Inches(6), y + Inches(1.1), Inches(1), Inches(0.35),
                 "\u25BC", size=22, color=GOLD, align=PP_ALIGN.CENTER)
    y += Inches(1.45)


# ════════════════════════════════════════════════════════════════
#  SLIDE 5 — DSA Implementations
# ════════════════════════════════════════════════════════════════
s = prs.slides.add_slide(prs.slide_layouts[6])
add_bg(s)
add_rect(s, Inches(0), Inches(0), Inches(13.333), Inches(1.1), NAVY)
add_text(s, Inches(0.6), Inches(0.25), Inches(12), Inches(0.7),
         "DSA Implementations", size=36, color=WHITE, bold=True)
add_line(s, Inches(0.6), Inches(1.0), Inches(5))

dsa_cards = [
    ("BST & AVL Tree", ["Book storage by ID (O(log n))", "AVL self-balancing rotations", "In-order traversal for sorted listing"]),
    ("Trie", ["Prefix-based book title search", "Auto-complete suggestions", "O(m) search where m = word length"]),
    ("Graph (BFS/DFS/Dijkstra)", ["Book similarity recommendations", "Shortest path between categories", "Connected component analysis"]),
    ("MaxHeap", ["Most borrowed books ranking", "Priority-based waiting queue", "O(log n) insert and extract-max"]),
    ("Sorting Algorithms", ["Merge Sort, Quick Sort, Bubble Sort", "Sort by title, author, or rating", "Comparative performance analysis"]),
    ("Greedy & DP", ["Optimal book allocation (Knapsack)", "Longest reading sequence (LIS)", "Budget-based book purchasing"]),
]

positions = [
    (0.5, 1.4), (4.6, 1.4), (8.7, 1.4),
    (0.5, 4.2), (4.6, 4.2), (8.7, 4.2),
]
for i, (title, items) in enumerate(dsa_cards):
    x, y = positions[i]
    add_card(s, Inches(x), Inches(y), Inches(3.8), Inches(2.5), title, items)


# ════════════════════════════════════════════════════════════════
#  SLIDE 6 — Class Design
# ════════════════════════════════════════════════════════════════
s = prs.slides.add_slide(prs.slide_layouts[6])
add_bg(s)
add_rect(s, Inches(0), Inches(0), Inches(13.333), Inches(1.1), NAVY)
add_text(s, Inches(0.6), Inches(0.25), Inches(12), Inches(0.7),
         "Class Design & Project Structure", size=36, color=WHITE, bold=True)
add_line(s, Inches(0.6), Inches(1.0), Inches(5))

add_card(s, Inches(0.5), Inches(1.4), Inches(3.8), Inches(2.7),
         "Models (3 Classes)", [
             "Book: id, title, author, category, available",
             "User: id, name, email, role (admin/student)",
             "BorrowRecord: userId, bookId, dates, status",
         ])

add_card(s, Inches(4.7), Inches(1.4), Inches(3.8), Inches(2.7),
         "Services (9 Classes)", [
             "BookService - CRUD with BST/AVL",
             "UserService - login, register, roles",
             "BorrowService - borrow/return logic",
             "SearchService - Trie search index",
             "AnalyticsService - stats & charts",
         ])

add_card(s, Inches(8.9), Inches(1.4), Inches(3.9), Inches(2.7),
         "DSA (8 Classes)", [
             "BST.java, AVLTree.java",
             "Trie.java, MaxHeap.java",
             "Graph.java, WaitingQueue.java",
             "SortingAlgorithms.java, GreedyDP.java",
         ])

add_card(s, Inches(0.5), Inches(4.4), Inches(6), Inches(2.5),
         "Design Patterns", [
             "Service-Oriented Architecture (SOA)",
             "MVC-like: ConsoleUI -> Services -> DSA -> Files",
             "Separation of Concerns across packages",
             "FileHandler for centralized data persistence",
         ])

add_card(s, Inches(7), Inches(4.4), Inches(5.8), Inches(2.5),
         "Package Structure", [
             "src/main/      - Main.java (entry point)",
             "src/models/     - Book, User, BorrowRecord",
             "src/services/   - 9 service classes",
             "src/dsa/        - 8 data structure classes",
             "src/ui/         - ConsoleUI.java",
         ])


# ════════════════════════════════════════════════════════════════
#  SLIDE 7 — CLI / Menu Flow
# ════════════════════════════════════════════════════════════════
s = prs.slides.add_slide(prs.slide_layouts[6])
add_bg(s)
add_rect(s, Inches(0), Inches(0), Inches(13.333), Inches(1.1), NAVY)
add_text(s, Inches(0.6), Inches(0.25), Inches(12), Inches(0.7),
         "CLI / Menu Flow", size=36, color=WHITE, bold=True)
add_line(s, Inches(0.6), Inches(1.0), Inches(5))

# Flow boxes
flow = [
    ("Main.java", ACCENT),
    ("Login / Register", RGBColor(0x26, 0xA6, 0x9A)),
    ("Role Check", RGBColor(0xAB, 0x47, 0xBC)),
    ("Student Menu", GREEN),
    ("Admin Menu", RGBColor(0xEF, 0x6C, 0x00)),
]
x_start = Inches(0.8)
for i, (label, color) in enumerate(flow):
    x = x_start + Inches(i * 2.5)
    add_rect(s, x, Inches(1.6), Inches(2), Inches(0.7), color)
    add_text(s, x, Inches(1.7), Inches(2), Inches(0.5),
             label, size=16, color=WHITE, bold=True, align=PP_ALIGN.CENTER)
    if i < len(flow) - 1:
        add_text(s, x + Inches(2), Inches(1.7), Inches(0.5), Inches(0.5),
                 "\u25B6", size=20, color=GOLD, align=PP_ALIGN.CENTER)

add_card(s, Inches(0.5), Inches(2.8), Inches(5.8), Inches(4),
         "Student Menu Options", [
             "1. Search Books (Trie prefix search)",
             "2. View All Books (AVL in-order traversal)",
             "3. Borrow a Book (BST lookup + availability)",
             "4. Return a Book (update BorrowRecord)",
             "5. View Borrow History",
             "6. Book Recommendations (Graph BFS/DFS)",
             "7. Sort Books (Merge/Quick/Bubble Sort)",
         ])

add_card(s, Inches(7), Inches(2.8), Inches(5.8), Inches(4),
         "Admin Menu Options", [
             "1. Add / Remove Books (BST insert/delete)",
             "2. View All Users & Borrow Records",
             "3. Analytics Dashboard (most borrowed, etc.)",
             "4. Generate Summary Report (to file)",
             "5. Graph Analysis (Dijkstra, BFS, DFS)",
             "6. Greedy/DP Optimization (Knapsack, LIS)",
             "7. Manage Waiting Queue (MaxHeap)",
         ])


# ════════════════════════════════════════════════════════════════
#  SLIDE 8 — Next Steps & Timeline
# ════════════════════════════════════════════════════════════════
s = prs.slides.add_slide(prs.slide_layouts[6])
add_bg(s)
add_rect(s, Inches(0), Inches(0), Inches(13.333), Inches(1.1), NAVY)
add_text(s, Inches(0.6), Inches(0.25), Inches(12), Inches(0.7),
         "Next Steps & Timeline", size=36, color=WHITE, bold=True)
add_line(s, Inches(0.6), Inches(1.0), Inches(5))

timeline = [
    ("Week 1-2", "Project Setup, Models & File I/O", ACCENT),
    ("Week 3-4", "BST, AVL Tree & Trie Search", RGBColor(0x26, 0xA6, 0x9A)),
    ("Week 5", "Graph (BFS/DFS/Dijkstra) & Sorting", RGBColor(0xAB, 0x47, 0xBC)),
    ("Week 6", "Greedy/DP (Knapsack, LIS)", RGBColor(0xEF, 0x6C, 0x00)),
    ("Week 7", "Analytics, Report & Final Testing", GREEN),
]

for i, (week, task, color) in enumerate(timeline):
    y = Inches(1.5) + Inches(i * 1.1)
    add_rect(s, Inches(1), y, Inches(2.5), Inches(0.8), color)
    add_text(s, Inches(1), y + Inches(0.15), Inches(2.5), Inches(0.5),
             week, size=20, color=WHITE, bold=True, align=PP_ALIGN.CENTER)
    add_text(s, Inches(3.8), y + Inches(0.15), Inches(8), Inches(0.5),
             task, size=18, color=LIGHT)
    add_text(s, Inches(3.5), y + Inches(0.15), Inches(0.5), Inches(0.5),
             "\u25B6", size=18, color=GOLD)


# ════════════════════════════════════════════════════════════════
#  SLIDE 9 — Thank You
# ════════════════════════════════════════════════════════════════
s = prs.slides.add_slide(prs.slide_layouts[6])
add_bg(s)
add_rect(s, Inches(0), Inches(0), Inches(13.333), Inches(0.08), GOLD)
add_rect(s, Inches(0), Inches(7.42), Inches(13.333), Inches(0.08), GOLD)

add_text(s, Inches(1), Inches(2.2), Inches(11), Inches(1),
         "Thank You!", size=60, color=WHITE, bold=True, align=PP_ALIGN.CENTER)
add_line(s, Inches(4.5), Inches(3.3), Inches(4))
add_text(s, Inches(1), Inches(3.6), Inches(11), Inches(0.6),
         "Questions & Answers", size=28, color=GOLD, align=PP_ALIGN.CENTER)
add_text(s, Inches(1), Inches(4.5), Inches(11), Inches(0.5),
         "LibraryNet - A DSA-Powered Library Management System",
         size=16, color=LIGHT, align=PP_ALIGN.CENTER)


# ════════════════════════════════════════════════════════════════
#  SAVE
# ════════════════════════════════════════════════════════════════
OUTPUT = "LibraryNet_Presentation.pptx"
prs.save(OUTPUT)
print(f"PPT saved: {os.path.abspath(OUTPUT)}")
print(f"Slides: {len(prs.slides)}")
