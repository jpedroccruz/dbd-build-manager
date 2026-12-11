#!/bin/bash

declare -A files=(
  ["item.txt"]="id;name;description;charges;rarity"
  ["item_addon.txt"]="id;name;description;rarity"
  ["item-item_addon.txt"]="item_id;item_addon_id"
  ["killer.txt"]="id;name;description;lore;chapter;is_dlc_character;difficulty;speed"
  ["killer_build.txt"]="id;name;description;killer_id"
  ["killer_build-addon.txt"]="killer_build_id;power_addon_id"
  ["killer_build-perk.txt"]="killer_build_id;killer_perk_id"
  ["killer_perk.txt"]="id;name;description;killer_id"
  ["power.txt"]="id;name;description;killer_id"
  ["power_addon.txt"]="id;name;description;rarity;power_id"
  ["survivor.txt"]="id;name;description;lore;chapter;is_dlc_character"
  ["survivor_build.txt"]="id;name;description;survivor_id"
  ["survivor_build-addon.txt"]="survivor_build_id;item_addon_id"
  ["survivor_build-perk.txt"]="survivor_build_id;survivor_perk_id"
  ["survivor_perk.txt"]="id;name;description;survivor_id"
)

for file in "${!files[@]}"; do
  echo "${files[$file]}" > "$file"
done

echo "Txt database created with headers."
