# KretekScan v4.0
A custom Polyglot Security Scanner (Java + C++ + Perl) built from scratch to bypass Cloudflare TLS fingerprinting and perform manual header analysis.

## Features
- **C++ Native Engine:** Fast port connectivity check via JNI.
- **Java HTTP Client:** Bypasses standard WAF blocks (uses browser-like User-Agent).
- **JSON Output:** Parses headers, status codes, and body snippets into valid JSON.

## How to Build & Run
1. Compile C++ Engine:
   `g++ -shared -fPIC -I$JAVA_HOME/include -I$JAVA_HOME/include/linux native/engine.cpp -o native/libengine.so`
2. Compile Java:
   `javac KretekScan.java`
3. Run:
   `java -Djava.library.path=./native KretekScan <URL>`
