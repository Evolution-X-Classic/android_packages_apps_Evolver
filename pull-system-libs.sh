#!/usr/bin/env bash
# SPDX-FileCopyrightText: The Evolution X Project
# SPDX-License-Identifier: Apache-2.0
#
# Copies what the Gradle build needs from an Android tree to system_libs/.
#
# Usage: ./pull-system-libs.sh [[<ssh host>:]<path to the tree>]
#
# The tree defaults to the one that this repo is in, and needs Spa-search built (m Spa-search).
# Then build with ./gradlew assembleDebug, or run the tests on a device with
# ./gradlew connectedDebugAndroidTest. This is for previews only, the ROM uses Android.bp.

set -euo pipefail

repo_dir="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
tree="${1:-$repo_dir/../../..}"

settingslib=frameworks/base/packages/SettingsLib
out=out/soong/.intermediates
m2=prebuilts/sdk/current/androidx/m2repository
sources=(
  Color/res
  Spa/search/src
  Spa/spa/res
  Spa/spa/src
)
material3=androidx/compose/material3/material3-android
jars=(
  "$out/external/protobuf/libprotobuf-java-lite/android_common/javac/libprotobuf-java-lite.jar"
  "$out/$settingslib/Spa/search/proto/Spa-search-protos-lite/android_common/javac/Spa-search-protos-lite.jar"
  "$out/$settingslib/search/SettingsLib-search/android_common/javac/SettingsLib-search.jar"
)

in_tree() {
  if [[ "$tree" == *:* ]]; then
    ssh "${tree%%:*}" "cd '${tree#*:}' && $1"
  else
    (cd "$tree" && eval "$1")
  fi
}

staging="$(mktemp -d "$repo_dir/.system_libs.XXXXXX")"
trap 'rm -rf "$staging"' EXIT

mkdir "$staging/SettingsLib"
in_tree "tar -C $settingslib -cf - ${sources[*]}" | tar -C "$staging/SettingsLib" -xf -

# A snapshot that no version on Google Maven matches.
mkdir "$staging/m2repository"
in_tree "tar -C $m2 --exclude=Android.bp --exclude='*sources*' --exclude='*.jsonl' -cf - $material3" |
  tar -C "$staging/m2repository" -xf -

if ! in_tree "ls ${jars[*]} > /dev/null"; then
  echo "Build them in the tree first: m Spa-search" >&2
  exit 1
fi
mkdir "$staging/jars"
in_tree "tar -cf - ${jars[*]}" | tar -C "$staging/jars" -xf -
find "$staging/jars" -name '*.jar' -exec mv {} "$staging" \;
rm -r "$staging/jars"

rm -rf "$repo_dir/system_libs"
mv "$staging" "$repo_dir/system_libs"
trap - EXIT
chmod 755 "$repo_dir/system_libs"
echo "Populated $repo_dir/system_libs"
