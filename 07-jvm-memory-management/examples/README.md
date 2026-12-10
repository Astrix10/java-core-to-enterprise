# JVM — Practical Diagnostic Lab

Source: [JvmDiagnosticsDemo.java](src/com/astrix/jvm/JvmDiagnosticsDemo.java)

## Compile and run (PowerShell)

    javac --release 21 -d out src/com/astrix/jvm/JvmDiagnosticsDemo.java
    java -Xms128m -Xmx256m -cp out com.astrix.jvm.JvmDiagnosticsDemo

## JDK diagnostic commands
Run these against a process you own or are authorized to inspect:

    jcmd -l
    jcmd <pid> VM.version
    jcmd <pid> VM.flags
    jcmd <pid> Thread.print
    jcmd <pid> GC.heap_info
    jstack <pid>
    jmap -histo:live <pid>

Enable unified GC logging:

    java -Xlog:gc*:file=gc.log:time,uptime,level,tags -cp out com.astrix.jvm.JvmDiagnosticsDemo

GC requests are hints, not deterministic instructions. A short sample is insufficient to diagnose a production memory leak.
