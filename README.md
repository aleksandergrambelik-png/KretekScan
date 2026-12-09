```markdown
# KretekScan v4.0 🚬

**KretekScan** is a custom, zero-dependency Polyglot Security Scanner built from scratch. It combines the high-level networking of **Java**, the raw performance of **C++**, and the text-parsing power of **Perl**. 

Built to bypass standard WAF blocks (like Cloudflare TLS fingerprinting) and perform deep manual header analysis.

## ⚡ Features
- **C++ Native Engine:** Fast port connectivity check via JNI (Java Native Interface). No third-party libraries.
- **Java HTTP Client:** Bypasses standard WAF blocks by mimicking browser User-Agents and TLS fingerprints.
- **JSON Output:** Parses headers, status codes, and body snippets into valid JSON format for easy extraction.
- **Perl Parser (Optional):** Colorizes and highlights missing security headers or leaked information.

---

## 🛠️ Complete Setup Tutorial (from Scratch)

This tutorial is specifically written for **Windows 10/11** users using **WSL 2 (Ubuntu)**. 

### Step 1: Install WSL & Ubuntu
If you haven't installed WSL yet, open **PowerShell as Administrator** and run:
```powershell
wsl --install -d Ubuntu
```
After rebooting, open Ubuntu from the Start Menu and create your UNIX username and password.

### Step 2: Install Required Dependencies
Once inside your Ubuntu terminal, update the package list and install the essential compilers and runtimes:
```bash
sudo apt update && sudo apt upgrade -y
sudo apt install build-essential openjdk-21-jdk-headless perl jq git -y
```
*(Note: `build-essential` includes `g++` for compiling the C++ engine, while `jq` is used for parsing JSON).*

### Step 3: Clone the Repository
Clone this repo to your WSL environment:
```bash
git clone https://github.com/aleksandergrambelik-png/KretekScan.git
cd KretekScan
```

### Step 4: Compile the C++ Native Engine
Compile the C++ engine into a shared object (`.so`). Ensure the `JAVA_HOME` path matches your JDK version (e.g., `java-21-openjdk-amd64`).
```bash
# Find your JAVA_HOME path first
echo $JAVA_HOME

# Compile the C++ engine (adjust the path if necessary)
g++ -shared -fPIC -I/usr/lib/jvm/java-21-openjdk-amd64/include -I/usr/lib/jvm/java-21-openjdk-amd64/include/linux native/engine.cpp -o native/libengine.so
```

### Step 5: Compile the Java Client
```bash
javac KretekScan.java
```

### Step 6: Run the Scanner
Run the tool, passing the C++ library path and the target URL:
```bash
java -Djava.library.path=./native KretekScan "https://target.com/path?q=test"
```

---

## 📊 Parsing the Output
KretekScan outputs valid JSON. You can pipe the output to `jq` to extract specific data.

**Save to file:**
```bash
java -Djava.library.path=./native KretekScan "https://target.com" > hasil.json
```

**Extract specific headers (e.g., `Set-Cookie`):**
```bash
jq '.headers."Set-Cookie"' hasil.json
```

**Check if C++ Engine detected open port 443:**
```bash
jq '.c_port_443_open' hasil.json
```

---

## 🧠 Why Polyglot?
Standard tools like `curl` or `nmap` often trigger Web Application Firewalls (WAF). By using Java's `HttpURLConnection` with a custom browser User-Agent, we can bypass basic WAF checks. The C++ engine provides raw socket capabilities for fast port checks, while Perl handles the heavy regex lifting for output parsing.

> *"They scan ports. I read souls."*

## 📜 License
This project is open-source and available under the MIT License. Use it responsibly.
```



