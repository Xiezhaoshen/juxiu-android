#!/usr/bin/env python3
from PIL import Image

input_path = "/Users/liuxiaopeng/Desktop/work/hzylf/1.png"
output_path = "/Users/liuxiaopeng/Desktop/work/hzylf/1.png"

img = Image.open(input_path)
if img.mode != 'RGBA':
    img = img.convert('RGBA')

width, height = img.size
pixels = img.load()

def row_is_clean(y):
    """判断一行是否主要是干净内容（杂色像素占比低）"""
    noise = 0
    total = 0
    for x in range(width):
        r, g, b, a = pixels[x, y]
        if a < 50:
            continue
        total += 1
        max_c, min_c = max(r, g, b), min(r, g, b)
        # 高饱和且亮度不高 = 杂色
        if max_c - min_c > 60 and max_c < 220:
            noise += 1
    if total == 0:
        return False
    return noise / total < 0.15

def col_is_clean(x):
    """判断一列是否主要是干净内容"""
    noise = 0
    total = 0
    for y in range(height):
        r, g, b, a = pixels[x, y]
        if a < 50:
            continue
        total += 1
        max_c, min_c = max(r, g, b), min(r, g, b)
        if max_c - min_c > 60 and max_c < 220:
            noise += 1
    if total == 0:
        return False
    return noise / total < 0.15

# 从四个方向找第一个干净的行列
top = 0
for y in range(height):
    if row_is_clean(y):
        top = y
        break

bottom = height - 1
for y in range(height - 1, -1, -1):
    if row_is_clean(y):
        bottom = y
        break

left = 0
for x in range(width):
    if col_is_clean(x):
        left = x
        break

right = width - 1
for x in range(width - 1, -1, -1):
    if col_is_clean(x):
        right = x
        break

print(f"Final crop: ({left}, {top}, {right}, {bottom})")

if left < right and top < bottom:
    final = img.crop((left, top, right + 1, bottom + 1))
    final.save(output_path)
    print(f"Final saved: {output_path}")
    print(f"Size: {final.size}")
else:
    print("No clean area found")
