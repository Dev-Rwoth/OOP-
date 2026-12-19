# Qn.3 (a) — Written Answer (6 marks)

**Question:** Differentiate clearly between the JDK, JRE and JVM, and trace the
five execution phases (Edit, Compile, Load, Verify, Execute) that enable Java's
'Write Once, Run Anywhere' (WORA) portability.

---

## 1. JDK vs JRE vs JVM

The three are **strictly nested**, not alternatives:

```
┌──────────────────────────────────────────────────┐
│  JDK  — Java Development Kit                     │
│  javac, javap, jdb, jar, javadoc                 │
│  ┌────────────────────────────────────────────┐  │
│  │  JRE — Java Runtime Environment            │  │
│  │  java.lang, java.util, java.io libraries   │  │
│  │  ┌──────────────────────────────────────┐  │  │
│  │  │  JVM — Java Virtual Machine          │  │  │
│  │  │  ClassLoader, Verifier, Interpreter, │  │  │
│  │  │  JIT Compiler, Garbage Collector     │  │  │
│  │  └──────────────────────────────────────┘  │  │
│  └────────────────────────────────────────────┘  │
└──────────────────────────────────────────────────┘
```

| | **JDK** | **JRE** | **JVM** |
|---|---|---|---|
| Stands for | Java Development Kit | Java Runtime Environment | Java Virtual Machine |
| Purpose | **Develop** Java programs | **Run** Java programs | **Execute** bytecode |
| Contains | JRE + development tools | JVM + core class libraries | Execution engine only |
| Key tools | `javac`, `javap`, `jdb`, `jar` | Class libraries, `java` launcher | ClassLoader, Verifier, JIT, GC |
| Can compile? | **Yes** | No | No |
| Can run? | Yes | Yes | Yes (bytecode only) |
| Platform-specific? | Yes | Yes | **Yes — this is the key** |
| Who needs it | Junior engineers writing the teller app | Branch teller terminals | Embedded inside the JRE |

**For the Kampala FinTech scenario:** the engineers' laptops need the **JDK**
to compile `TellerApp.java`. The Windows branch desktops, Linux cloud servers
and macOS laptops need only the **JRE** to run the resulting `TellerApp.class`.

## 2. How WORA actually works

The portability comes from a deliberate inversion:

> **The bytecode is identical everywhere; the JVM is different everywhere.**

Traditional C/C++ compiles straight to machine code, so a Windows `.exe` cannot
run on Linux — you must recompile per platform. Java inserts an intermediate
layer:

```
   TellerApp.java  ──javac──>  TellerApp.class  (platform-INDEPENDENT bytecode)
                                      │
                 ┌────────────────────┼────────────────────┐
                 ▼                    ▼                    ▼
          Windows JVM            Linux JVM            macOS JVM
                 │                    │                    │
                 ▼                    ▼                    ▼
          x86 machine code     x86 machine code     ARM machine code
```

The **same** `.class` file is shipped to all three. Each platform's JVM
translates the bytecode into its own native instructions. The JVM is therefore
**not** portable — three separate JVMs exist — but it is precisely that
non-portability which makes the *program* portable.

Verified on the examination machine:

```
   Operating system   : Windows 11 10.0 (amd64)
   JVM name           : Java HotSpot(TM) 64-Bit Server VM
   Java language spec : 26
```

Only these lines change between branches; the bytecode does not.

## 3. The five execution phases

### Phase 1 — EDIT
The engineer writes `TellerApp.java` in a text editor or IDE. Output is a plain
`.java` **source file** in human-readable Java. Tool: any editor. **No Java
software is strictly required at this phase.**

### Phase 2 — COMPILE
`javac TellerApp.java` invokes the compiler, which performs lexical, syntactic
and semantic analysis, reports errors such as a missing semicolon or a type
mismatch, and emits `TellerApp.class` containing **bytecode** — the instruction
set of the virtual machine, not of any real processor. Tool: **javac**, part of
the **JDK**. This phase happens **once**, on the developer's machine.

### Phase 3 — LOAD
`java TellerApp` starts the JVM. The **ClassLoader subsystem** locates the
`.class` file on the classpath, reads it into the Method Area, and creates the
corresponding `Class` object.

Loading follows the **parent-delegation model**, observed in the demonstration:

```
   This class was loaded by : AppClassLoader
   Its parent               : PlatformClassLoader
   String.class loaded by   : null   <- the Bootstrap loader
```

A loader always asks its parent **first**. This is a security measure: a
malicious `java.lang.String` planted on the classpath can never be loaded,
because the Bootstrap loader supplies the genuine one first.

### Phase 4 — VERIFY
The **Bytecode Verifier** inspects the loaded bytecode *before* any instruction
runs, confirming that the code does not forge pointers, does not overflow or
underflow the operand stack, respects access modifiers, and that every branch
target and type is valid.

This is why Java is **memory-safe**. For a FinTech teller terminal handling
customer funds, this phase is a genuine security control: tampered or corrupt
bytecode is rejected with a `VerifyError` rather than being executed.

### Phase 5 — EXECUTE
The **Execution Engine** runs the verified bytecode using two mechanisms:

- The **Interpreter** reads and executes bytecode instruction by instruction.
  It starts immediately but is comparatively slow.
- The **JIT (Just-In-Time) Compiler** detects "hot spots" — frequently executed
  methods and loops — and compiles them to **native machine code**, which is
  then reused.

Observed in the demonstration:

```
   20,000,000 VAT operations in 27 ms
```

Twenty million floating-point operations in 27 ms is far beyond pure
interpretation; the loop was JIT-compiled to native code mid-run. The
**Garbage Collector** runs throughout, reclaiming unreachable heap objects.

## 4. Summary table

| Phase | Action | Performed by | Input → Output |
|---|---|---|---|
| 1. Edit | Write source | Developer | (idea) → `.java` |
| 2. Compile | Translate to bytecode | **javac** (JDK) | `.java` → `.class` |
| 3. Load | Read class into memory | ClassLoader (**JVM**) | `.class` → Method Area |
| 4. Verify | Check bytecode safety | Verifier (**JVM**) | bytecode → trusted bytecode |
| 5. Execute | Run the program | Interpreter + JIT (**JVM**) | bytecode → native code |

**Phases 1–2 occur once, on the developer's JDK. Phases 3–5 occur on every run,
on each branch's JVM.** That split is exactly what Write Once, Run Anywhere
means.
