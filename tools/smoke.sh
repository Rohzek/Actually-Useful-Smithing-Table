#!/usr/bin/env bash
# Boots a dedicated server per difficulty and checks that every recipe, tag and advancement loads.
# Usage: tools/smoke.sh <minecraft version>   (after building that version)
set -euo pipefail
mc="$1"
run="versions/$mc/run"
recipes="versions/$mc/build/resources/main/data/actuallyusefulsmithingtable/recipe"
count() { find "$@" -name '*.json' | wc -l; }
always=$(( $(count "$recipes" -maxdepth 1) + $(count "$recipes/upgrade" -maxdepth 1) ))
mkdir -p "$run/config"
echo "eula=true" > "$run/eula.txt"
for difficulty in easy hard; do
    expected=$(( always + $(count "$recipes/upgrade/$difficulty") ))
    printf '[General]\nisDebug = false\ndifficulty = "%s"\nrepairOnNormal = true\nrepairOnHard = false\n' "$difficulty" > "$run/config/actuallyusefulsmithingtable-common.toml"
    log="/tmp/server-$difficulty.log"
    timeout 600 ./gradlew ":$mc:runServer" --console=plain > "$log" 2>&1 &
    pid=$!
    until grep -qE 'Loaded [0-9]+ smithing table mod recipes' "$log"; do
        if ! kill -0 "$pid" 2>/dev/null; then
            grep -vE 'GameLocator|Masking' "$log" | grep -E -A3 'ERROR|FATAL|Exception|Caused by' | head -80
            exit 1
        fi
        sleep 5
    done
    pkill -f 'net.neoforged.devlaunch.Main' || true
    wait "$pid" || true
    while pgrep -f 'net.neoforged.devlaunch.Main' > /dev/null; do sleep 2; done
    rm -rf "$run/world"
    if grep -E -A4 "(Parsing error loading|Couldn't parse data file|Couldn't load tag|Couldn't load advancements?).*" "$log" | grep -m20 -B2 -A2 'actuallyusefulsmithingtable'; then exit 1; fi
    loaded=$(grep -oE 'Loaded [0-9]+ smithing table mod recipes' "$log" | head -1 | grep -oE '[0-9]+')
    echo "$mc $difficulty: $loaded of $expected recipes"
    [ "$loaded" -eq "$expected" ] || { grep -E -A2 'actuallyusefulsmithingtable:' "$log" | grep -E 'ERROR|WARN' | head -20; exit 1; }
done
echo "$mc OK"
