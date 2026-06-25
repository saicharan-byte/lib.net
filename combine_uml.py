"""
Combine LibraryNet UML Part 1 & Part 2 into one clean image with a neat legend.
"""
from PIL import Image, ImageDraw, ImageFont
import os

# ─── Paths ───────────────────────────────────────────────────────────────
CONV_DIR = r"C:\Users\saich\.gemini\antigravity\brain\fa401834-dba5-498c-898c-1117bb88991b"
PART1 = os.path.join(CONV_DIR, "librarynet_uml_part1_1782369850996.png")
PART2 = os.path.join(CONV_DIR, "librarynet_uml_part2_1782369879351.png")
OUTPUT = r"c:\java\1st-YEAR java\1-3 java\LibraryNet\LibraryNet_Complete_UML.png"

# ─── Settings ────────────────────────────────────────────────────────────
PADDING = 60
INNER_GAP = 40           # gap between the two diagrams
TITLE_HEIGHT = 120        # space for the unified title
LEGEND_HEIGHT = 260       # space for the unified legend
BG_COLOR = (255, 255, 255)
TITLE_BG = (15, 32, 65)  # dark navy for title bar
BORDER_COLOR = (60, 60, 60)

# ─── Try loading nice fonts, fall back to default ────────────────────────
def get_font(size, bold=False):
    candidates = [
        "arialbd.ttf" if bold else "arial.ttf",
        "calibrib.ttf" if bold else "calibri.ttf",
        "segoeui.ttf",
    ]
    for name in candidates:
        try:
            return ImageFont.truetype(name, size)
        except (OSError, IOError):
            pass
    # fallback
    try:
        return ImageFont.truetype("arial.ttf", size)
    except:
        return ImageFont.load_default()

title_font    = get_font(44, bold=True)
subtitle_font = get_font(28, bold=False)
legend_title  = get_font(26, bold=True)
legend_font   = get_font(22, bold=False)
legend_bold   = get_font(22, bold=True)
note_font     = get_font(20, bold=False)

# ─── Load images ─────────────────────────────────────────────────────────
img1 = Image.open(PART1).convert("RGBA")
img2 = Image.open(PART2).convert("RGBA")

# Crop out the old legends and titles from Part 1 & Part 2
# We'll crop ~90px from bottom (old legend) and ~70px from top (old title)
TOP_CROP = 75     # remove old title area
BOT_CROP_1 = 100  # remove old legend from Part 1
BOT_CROP_2 = 140  # remove old legend + notes from Part 2

img1_cropped = img1.crop((0, TOP_CROP, img1.width, img1.height - BOT_CROP_1))
img2_cropped = img2.crop((0, TOP_CROP, img2.width, img2.height - BOT_CROP_2))

# Scale both to same width for neat stacking
TARGET_W = max(img1_cropped.width, img2_cropped.width)

def scale_to_width(img, target_w):
    ratio = target_w / img.width
    new_h = int(img.height * ratio)
    return img.resize((target_w, new_h), Image.LANCZOS)

img1_scaled = scale_to_width(img1_cropped, TARGET_W)
img2_scaled = scale_to_width(img2_cropped, TARGET_W)

# ─── Calculate final canvas size ─────────────────────────────────────────
canvas_w = TARGET_W + 2 * PADDING
canvas_h = (TITLE_HEIGHT + PADDING // 2
            + img1_scaled.height
            + INNER_GAP
            + img2_scaled.height
            + INNER_GAP
            + LEGEND_HEIGHT
            + PADDING)

canvas = Image.new("RGB", (canvas_w, canvas_h), BG_COLOR)
draw = ImageDraw.Draw(canvas)

# ─── Draw title bar ──────────────────────────────────────────────────────
draw.rectangle([(0, 0), (canvas_w, TITLE_HEIGHT)], fill=TITLE_BG)

title_text = "LibraryNet — Library Management System"
bbox = draw.textbbox((0, 0), title_text, font=title_font)
tw = bbox[2] - bbox[0]
draw.text(((canvas_w - tw) // 2, 18), title_text, fill=(255, 255, 255), font=title_font)

sub_text = "Complete UML Class Diagram  •  22 Classes  •  6 Packages"
bbox2 = draw.textbbox((0, 0), sub_text, font=subtitle_font)
sw = bbox2[2] - bbox2[0]
draw.text(((canvas_w - sw) // 2, 72), sub_text, fill=(180, 210, 255), font=subtitle_font)

# ─── Paste Part 1 ────────────────────────────────────────────────────────
y_cursor = TITLE_HEIGHT + PADDING // 2

# Section label for Part 1
label1 = "▌ Part 1 — Models, DSA Classes & FileHandler"
draw.text((PADDING, y_cursor), label1, fill=(30, 90, 160), font=legend_bold)
y_cursor += 32

canvas.paste(img1_scaled, (PADDING, y_cursor))
# light border
draw.rectangle(
    [(PADDING - 2, y_cursor - 2),
     (PADDING + img1_scaled.width + 2, y_cursor + img1_scaled.height + 2)],
    outline=(180, 200, 220), width=2
)
y_cursor += img1_scaled.height + INNER_GAP

# ─── Paste Part 2 ────────────────────────────────────────────────────────
label2 = "▌ Part 2 — UI, Services & Relationships"
draw.text((PADDING, y_cursor), label2, fill=(30, 90, 160), font=legend_bold)
y_cursor += 32

canvas.paste(img2_scaled, (PADDING, y_cursor))
draw.rectangle(
    [(PADDING - 2, y_cursor - 2),
     (PADDING + img2_scaled.width + 2, y_cursor + img2_scaled.height + 2)],
    outline=(180, 200, 220), width=2
)
y_cursor += img2_scaled.height + INNER_GAP

# ─── Draw unified legend ─────────────────────────────────────────────────
legend_y = y_cursor
legend_w = canvas_w - 2 * PADDING
legend_box_h = LEGEND_HEIGHT - 20

# Legend background
draw.rounded_rectangle(
    [(PADDING, legend_y), (PADDING + legend_w, legend_y + legend_box_h)],
    radius=12, fill=(245, 248, 255), outline=(100, 130, 180), width=2
)

# Legend title
draw.text((PADDING + 24, legend_y + 12), "LEGEND — UML Relationship Notation",
          fill=(15, 32, 65), font=legend_title)

# Divider line
draw.line([(PADDING + 24, legend_y + 48), (PADDING + legend_w - 24, legend_y + 48)],
          fill=(150, 170, 200), width=1)

# ─── Legend items (2 columns) ────────────────────────────────────────────
col1_x = PADDING + 40
col2_x = PADDING + legend_w // 2 + 20
item_y = legend_y + 62
line_h = 36

def draw_diamond(draw, x, y, size, fill_color, outline_color):
    """Draw a diamond shape."""
    points = [(x, y - size), (x + size, y), (x, y + size), (x - size, y)]
    draw.polygon(points, fill=fill_color, outline=outline_color)

def draw_arrow(draw, x1, y1, x2, y2, color, width=2, dashed=False):
    """Draw an arrow line."""
    if dashed:
        dash_len = 8
        gap = 6
        dx = x2 - x1
        dy = y2 - y1
        length = (dx**2 + dy**2)**0.5
        steps = int(length / (dash_len + gap))
        for i in range(steps):
            sx = x1 + dx * (i * (dash_len + gap)) / length
            sy = y1 + dy * (i * (dash_len + gap)) / length
            ex = x1 + dx * (i * (dash_len + gap) + dash_len) / length
            ey = y1 + dy * (i * (dash_len + gap) + dash_len) / length
            draw.line([(sx, sy), (ex, ey)], fill=color, width=width)
    else:
        draw.line([(x1, y1), (x2, y2)], fill=color, width=width)
    # arrowhead
    draw.polygon([(x2, y2), (x2 - 8, y2 - 5), (x2 - 8, y2 + 5)], fill=color)

# Column 1 items
items_col1 = [
    ("composition", "Composition (filled diamond) — strong ownership"),
    ("aggregation", "Aggregation (empty diamond) — weak ownership"),
    ("association", "Association (solid arrow) — uses / references"),
    ("dependency", "Dependency (dashed arrow) — depends on"),
]

items_col2 = [
    ("1", '"1"  — exactly one instance'),
    ("0..*", '"0..*"  — zero or more instances'),
    ("3", '"3"  — exactly three (SearchService → Trie)'),
    ("note", "22 total Java classes across 6 packages"),
]

for i, (sym, text) in enumerate(items_col1):
    cy = item_y + i * line_h
    sx = col1_x

    if sym == "composition":
        draw_diamond(draw, sx + 8, cy + 10, 8, (30, 30, 30), (30, 30, 30))
        draw.line([(sx + 16, cy + 10), (sx + 50, cy + 10)], fill=(30, 30, 30), width=2)
        draw.polygon([(sx + 50, cy + 10), (sx + 44, cy + 5), (sx + 44, cy + 15)], fill=(30, 30, 30))
    elif sym == "aggregation":
        draw_diamond(draw, sx + 8, cy + 10, 8, (255, 255, 255), (30, 30, 30))
        draw.line([(sx + 16, cy + 10), (sx + 50, cy + 10)], fill=(30, 30, 30), width=2)
        draw.polygon([(sx + 50, cy + 10), (sx + 44, cy + 5), (sx + 44, cy + 15)], fill=(30, 30, 30))
    elif sym == "association":
        draw.line([(sx, cy + 10), (sx + 44, cy + 10)], fill=(30, 30, 30), width=2)
        draw.polygon([(sx + 50, cy + 10), (sx + 42, cy + 5), (sx + 42, cy + 15)], fill=(30, 30, 30))
    elif sym == "dependency":
        draw_arrow(draw, sx, cy + 10, sx + 50, cy + 10, (100, 100, 100), width=2, dashed=True)

    draw.text((sx + 60, cy + 1), text, fill=(40, 40, 40), font=legend_font)

for i, (sym, text) in enumerate(items_col2):
    cy = item_y + i * line_h
    sx = col2_x

    if sym in ("1", "0..*", "3"):
        # Draw the multiplicity label in a small box
        draw.rounded_rectangle([(sx, cy + 2), (sx + 36, cy + 22)],
                               radius=4, fill=(220, 235, 255), outline=(80, 120, 180))
        bbox_m = draw.textbbox((0, 0), sym, font=legend_bold)
        mw = bbox_m[2] - bbox_m[0]
        draw.text((sx + (36 - mw) // 2, cy + 2), sym, fill=(20, 60, 140), font=legend_bold)
    elif sym == "note":
        draw.text((sx, cy + 1), "📌", fill=(40, 40, 40), font=legend_font)

    draw.text((sx + 44, cy + 1), text, fill=(40, 40, 40), font=legend_font)

# ─── Color key strip at bottom of legend ─────────────────────────────────
color_y = item_y + 4 * line_h + 8
draw.line([(PADDING + 24, color_y - 4), (PADDING + legend_w - 24, color_y - 4)],
          fill=(150, 170, 200), width=1)

color_items = [
    ((210, 230, 210), "Models"),
    ((200, 215, 240), "DSA Classes"),
    ((255, 220, 180), "Services"),
    ((255, 210, 210), "UI / Main"),
    ((210, 240, 230), "Data Layer"),
]

cx = col1_x
for color, label in color_items:
    draw.rounded_rectangle([(cx, color_y + 4), (cx + 22, color_y + 22)],
                           radius=3, fill=color, outline=(80, 80, 80))
    draw.text((cx + 28, color_y + 3), label, fill=(40, 40, 40), font=legend_font)
    bbox_l = draw.textbbox((0, 0), label, font=legend_font)
    cx += 28 + (bbox_l[2] - bbox_l[0]) + 40

# ─── Save ────────────────────────────────────────────────────────────────
canvas.save(OUTPUT, "PNG", dpi=(300, 300))
print(f"✅ Combined UML saved to: {OUTPUT}")
print(f"   Size: {canvas.width} x {canvas.height} px")
