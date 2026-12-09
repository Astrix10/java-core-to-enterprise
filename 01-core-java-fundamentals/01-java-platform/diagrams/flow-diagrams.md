# Flow Diagrams — Java Platform and Program Execution

These diagrams are the static, GitHub-rendered companion to [animated-flow-diagrams.html](animated-flow-diagrams.html). Read the explanations under each diagram; the animations highlight the same sequence one stage at a time.

## 1. Source code to running application

```mermaid
flowchart LR
    A["Main.java<br/>Source code"] --> B["javac<br/>Compiler"]
    B --> C["Main.class<br/>Class file / bytecode"]
    C --> D["JVM<br/>Load, link, initialize"]
    D --> E["Execution<br/>Program runs"]
```

**Explanation:** The compiler parses and checks the Java source, then normally emits class files. The JVM loads the required classes, links and initializes them, and executes their bytecode. The class file is not a native OS executable.

## 2. JVM class lifecycle

```mermaid
flowchart TD
    A["Loading<br/>Locate class bytes"] --> B["Linking"]
    B --> C["Verification<br/>Check format and bytecode constraints"]
    C --> D["Preparation<br/>Allocate static fields with default values"]
    D --> E["Resolution<br/>Resolve symbolic references"]
    E --> F["Initialization<br/>Run static field initializers and blocks"]
    F --> G["Class available for active use"]
```

**Explanation:** Linking consists of verification, preparation and resolution. Resolution can be lazy. Preparation assigns default values to static fields; explicit static initialization code runs during initialization.

## 3. Bytecode execution, interpretation and JIT

```mermaid
flowchart TD
    A["Loaded class bytecode"] --> B["JVM execution engine"]
    B --> C["Runtime profiling"]
    C --> D{"Frequently executed path?"}
    D -- "No / cold code" --> E["Interpreter continues execution"]
    D -- "Yes / hot code" --> F["JIT compiler"]
    F --> G["Optimized native machine code"]
    G --> H["CPU executes optimized code"]
    E --> I["Program continues"]
    H --> I
```

**Explanation:** JVM implementations may interpret bytecode and compile frequently executed paths to native code. Runtime profiling helps decide which paths are worth optimizing. Exact policies are implementation-specific.

## 4. JDK tools and JVM responsibilities

```mermaid
flowchart LR
    A["Developer"] --> B["JDK"]
    B --> C["javac"]
    C --> D[".class files"]
    B --> E["java launcher"]
    D --> E
    E --> F["JVM"]
    F --> G["Application execution"]
    B --> H["jshell / javap / javadoc"]
```

**Explanation:** The JDK is the development distribution and provides tools. The compiler creates class files, the launcher starts the runtime, and the JVM executes the classes. JShell, Javap and Javadoc support interactive use, inspection and documentation generation.


## 5. Major sections of a class file

```mermaid
flowchart TD
    A["Class-file header<br/>Magic number and version"] --> B["Constant pool<br/>Constants and symbolic references"]
    B --> C["Class metadata<br/>Access flags, this/super, interfaces"]
    C --> D["Fields and methods<br/>Member declarations and descriptors"]
    D --> E["Attributes<br/>Code, exceptions, debug and metadata"]
```

**Explanation:** The class file is a structured binary, not just raw bytecode. The header identifies the format and version. The constant pool stores constants and symbolic references. Class metadata identifies the type and its relationships. Field and method tables describe members. Attributes carry additional information; concrete method bytecode is stored in a method's `Code` attribute.

## 6. Command-line arguments reaching `main`

```mermaid
flowchart LR
    A["java Main alpha 21"] --> B["Java launcher"]
    B --> C["Locate Main class"]
    C --> D["JVM loads and initializes class"]
    D --> E["Invoke main(String[] args)"]
    E --> F["args[0] = \"alpha\""]
    E --> G["args[1] = \"21\""]
```

**Explanation:** The launcher identifies the class to run and supplies the remaining command-line tokens as strings. In this example, `args[0]` is `"alpha"` and `args[1]` is `"21"`. The application must parse and validate numeric input itself.
