# Ground truth (GitHub Actions run 49154382312)

The exact RoomAllocator from the task, compiled once to Java 7 bytecode and run unchanged in each image with no JVM options or -D properties. TableProbe (evidence only) reports HashMap's internal table length after each put.

```
=== tomcat:8.0-jre7 ===
java.version=1.7.0_181 jdk.map.althashing.threshold=null
put #1 ENGL393 hashCode=-885796737 table=16
put #2 HIST331 hashCode=1644888943 table=16
put #3 PHYS110 hashCode=131863998 table=16
put #4 BIOL443 hashCode=610902735 table=16
put #5 ECON262 hashCode=-1193270703 table=16
put #6 CHEM381 hashCode=1460571007 table=16
put #7 STAT172 hashCode=-1179176968 table=16
put #8 ENGL456 hashCode=-885795897 table=16
put #9 STAT312 hashCode=-1179175232 table=16
put #10 CHEM255 hashCode=1460569957 table=16
put #11 MATH313 hashCode=1558972813 table=16
put #12 LING205 hashCode=894930433 table=16
put #13 PHIL451 hashCode=116882133 table=16
order after data/main.csv: [ENGL393, PHYS110, CHEM381, ENGL456, STAT312, CHEM255, PHIL451, HIST331, LING205, MATH313, STAT172, BIOL443, ECON262]
put #14 CHEM421 hashCode=1460571782 table=16
put #15 GEOL161 hashCode=638934417 table=32
put #16 ENGL279 hashCode=-885797754 table=32
order after data/late.csv: [STAT312, HIST331, MATH313, ECON262, ENGL393, GEOL161, PHYS110, CHEM381, ENGL456, CHEM255, CHEM421, PHIL451, BIOL443, STAT172, LING205, ENGL279]
PROVISIONAL off-site: [PHIL451, MATH313, ECON262] seats=487
FINAL off-site: [ENGL393, CHEM255, PHIL451, LING205, ENGL279] seats=673
=== tomcat:7.0-jre8 ===
java.version=1.8.0_212 jdk.map.althashing.threshold=null
put #1 ENGL393 hashCode=-885796737 table=16
put #2 HIST331 hashCode=1644888943 table=16
put #3 PHYS110 hashCode=131863998 table=16
put #4 BIOL443 hashCode=610902735 table=16
put #5 ECON262 hashCode=-1193270703 table=16
put #6 CHEM381 hashCode=1460571007 table=16
put #7 STAT172 hashCode=-1179176968 table=16
put #8 ENGL456 hashCode=-885795897 table=16
put #9 STAT312 hashCode=-1179175232 table=16
put #10 CHEM255 hashCode=1460569957 table=16
put #11 MATH313 hashCode=1558972813 table=16
put #12 LING205 hashCode=894930433 table=16
put #13 PHIL451 hashCode=116882133 table=32
order after data/main.csv: [MATH313, PHYS110, PHIL451, HIST331, BIOL443, CHEM255, ENGL393, STAT172, ECON262, CHEM381, ENGL456, LING205, STAT312]
put #14 CHEM421 hashCode=1460571782 table=32
put #15 GEOL161 hashCode=638934417 table=32
put #16 ENGL279 hashCode=-885797754 table=32
order after data/late.csv: [MATH313, PHYS110, PHIL451, HIST331, GEOL161, BIOL443, CHEM421, CHEM255, ENGL393, STAT172, ECON262, CHEM381, ENGL456, ENGL279, LING205, STAT312]
PROVISIONAL off-site: [CHEM255, ENGL393, ECON262] seats=505
FINAL off-site: [CHEM255, ENGL393, ECON262, LING205, STAT312] seats=703
=== openjdk:8u111-jre ===
java.version=1.8.0_111 jdk.map.althashing.threshold=null
put #1 ENGL393 hashCode=-885796737 table=16
put #2 HIST331 hashCode=1644888943 table=16
put #3 PHYS110 hashCode=131863998 table=16
put #4 BIOL443 hashCode=610902735 table=16
put #5 ECON262 hashCode=-1193270703 table=16
put #6 CHEM381 hashCode=1460571007 table=16
put #7 STAT172 hashCode=-1179176968 table=16
put #8 ENGL456 hashCode=-885795897 table=16
put #9 STAT312 hashCode=-1179175232 table=16
put #10 CHEM255 hashCode=1460569957 table=16
put #11 MATH313 hashCode=1558972813 table=16
put #12 LING205 hashCode=894930433 table=16
put #13 PHIL451 hashCode=116882133 table=32
order after data/main.csv: [MATH313, PHYS110, PHIL451, HIST331, BIOL443, CHEM255, ENGL393, STAT172, ECON262, CHEM381, ENGL456, LING205, STAT312]
put #14 CHEM421 hashCode=1460571782 table=32
put #15 GEOL161 hashCode=638934417 table=32
put #16 ENGL279 hashCode=-885797754 table=32
order after data/late.csv: [MATH313, PHYS110, PHIL451, HIST331, GEOL161, BIOL443, CHEM421, CHEM255, ENGL393, STAT172, ECON262, CHEM381, ENGL456, ENGL279, LING205, STAT312]
PROVISIONAL off-site: [CHEM255, ENGL393, ECON262] seats=505
FINAL off-site: [CHEM255, ENGL393, ECON262, LING205, STAT312] seats=703
```
