#!/usr/bin/env bash

# clean_script.sh
# Usage:
#   ./clean_script.sh          # actually delete generated files
#   ./clean_script.sh --preview  # show what would be deleted

# Enable extended globbing for pattern matching
shopt -s extglob

# Check for preview (dry‑run) flag
PREVIEW=false
if [[ "$1" == "--preview" || "$1" == "-n" ]]; then
    PREVIEW=true
fi

# Helper: either echo or execute a command
run_cmd() {
    if $PREVIEW; then
        echo "[DRY-RUN] $*"
    else
        eval "$@"
    fi
}

# 1) Remove all regular files except .sh, .g4, and Ctester.cpp
for file in !(*.sh|*.g4|Ctester.cpp|str_list.cpp|2105150_scope_table.cpp|2105150_symbol_table.cpp|2105150_scope_table.hpp|icg.out|code.asm|optcode.asm); do
    if [[ -f "$file" ]]; then
        run_cmd rm -f -- "'$file'"
    fi
done

# 2) Remove the 'output' directory if it exists
if [[ -d output ]]; then
    run_cmd rm -rf -- output
fi

# Finished
if $PREVIEW; then
    echo
    echo "Preview complete. No files were deleted."
else
    echo
    echo "Cleanup complete."
fi
