#!/bin/sh
# Run from the repository root using JDK 8 and Eclipse ECJ 4.6.1.
set -eu
: "${FREEJ2ME:?set FREEJ2ME to the FreeJ2ME source directory}"
: "${ECJ_JAR:?set ECJ_JAR to the Eclipse ECJ JAR file}"
work=$(mktemp -d)
trap 'rm -rf "$work"' EXIT HUP INT TERM
mkdir -p "$work/emu" "$work/probe" build
find "$FREEJ2ME/src" -name '*.java' -print | sed 's/.*/"&"/' > "$work/sources"
javac -d "$work/emu" @"$work/sources" tools/VerifyNativeFpsTiming.java
java -jar "$ECJ_JAR" -1.3 -target cldc1.1 -classpath "$work/emu" -d "$work/probe" \
    tools/NativeFpsTiming.java tools/Airborne31.java
jar cfm build/e27-native-timing-probe.jar tools/native-fps-timing.mf -C "$work/probe" .
awk 'NF==0 { print "Stress-Paint: yes"; print ""; next } { print }' \
    tools/native-fps-timing.mf > "$work/stress.mf"
jar cfm build/e27-native-timing-stress.jar "$work/stress.mf" -C "$work/probe" .
java -Djava.awt.headless=true -cp "$work/emu" VerifyNativeFpsTiming build/e27-native-timing-probe.jar normal
java -Djava.awt.headless=true -cp "$work/emu" VerifyNativeFpsTiming build/e27-native-timing-stress.jar stress
