#!/bin/bash

files=(
  "item.txt"
  "item_addon.txt"
  "item-item_addon.txt"
  "killer.txt"
  "killer_build.txt"
  "killer_build-addon.txt"
  "killer_build-perk.txt"
  "killer_perk.txt"
  "power.txt"
  "power_addon.txt"
  "survivor.txt"
  "survivor_build.txt"
  "survivor_build-addon.txt"
  "survivor_build-perk.txt"
  "survivor_perk.txt"
)

for file in "${files[@]}"; do
  touch "$file"
done

echo "Txt database created."
