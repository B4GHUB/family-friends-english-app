import os
from PIL import Image, ImageDraw

src_path = "/app/app/src/main/res/drawable/family_friends_icon_1795787765687.jpg"
if not os.path.exists(src_path):
    # fallback find any jpg in drawable
    drawables = os.listdir("/app/app/src/main/res/drawable")
    for d in drawables:
        if "family_friends_icon" in d and d.endswith(".jpg"):
            src_path = os.path.join("/app/app/src/main/res/drawable", d)
            break

img = Image.open(src_path).convert("RGBA")
base_dir = "/app/app/src/main/res"
specs = {"mdpi": 48, "hdpi": 72, "xhdpi": 96, "xxhdpi": 144, "xxxhdpi": 192}

for density, size in specs.items():
    dir_path = os.path.join(base_dir, f"mipmap-{density}")
    os.makedirs(dir_path, exist_ok=True)
    
    # Square icon
    resized = img.resize((size, size), Image.Resampling.LANCZOS)
    sq_path = os.path.join(dir_path, "ic_launcher.png")
    resized.save(sq_path, "PNG")
    
    webp_sq = os.path.join(dir_path, "ic_launcher.webp")
    if os.path.exists(webp_sq):
        os.remove(webp_sq)
        
    # Round icon with circular mask
    mask = Image.new("L", (size, size), 0)
    draw = ImageDraw.Draw(mask)
    draw.ellipse((0, 0, size, size), fill=255)
    
    round_img = Image.new("RGBA", (size, size), (0, 0, 0, 0))
    round_img.paste(resized, (0, 0), mask=mask)
    
    round_path = os.path.join(dir_path, "ic_launcher_round.png")
    round_img.save(round_path, "PNG")
    
    webp_round = os.path.join(dir_path, "ic_launcher_round.webp")
    if os.path.exists(webp_round):
        os.remove(webp_round)

print("Icons generated successfully!")
