[CmdletBinding()]
param(
    [ValidateSet("21")]
    [string]$Release = "21"
)

$ErrorActionPreference = "Stop"
$ExamplesRoot = $PSScriptRoot
$TempRoot = Join-Path ([System.IO.Path]::GetTempPath()) ("java-core-enterprise-chapter1-" + [Guid]::NewGuid().ToString("N"))

function Write-Section {
    param([string]$Message)
    Write-Host ""
    Write-Host ("=== " + $Message + " ===") -ForegroundColor Cyan
}

function Invoke-JavaLab {
    param(
        [string]$Name,
        [string[]]$Sources,
        [string]$MainClass,
        [string]$ExpectedText,
        [string[]]$ProgramArguments = @(),
        [bool]$ExpectRuntimeFailure = $false,
        [bool]$InspectBytecode = $false
    )

    Write-Section $Name

    $OutputDirectory = Join-Path $TempRoot ($Name -replace '[^a-zA-Z0-9]+', '-')
    New-Item -ItemType Directory -Force -Path $OutputDirectory | Out-Null

    $ResolvedSources = @()
    foreach ($Source in $Sources) {
        $FullPath = Join-Path $ExamplesRoot $Source
        if (-not (Test-Path -LiteralPath $FullPath)) {
            throw ("Source file not found: " + $FullPath)
        }
        $ResolvedSources += (Resolve-Path -LiteralPath $FullPath).Path
    }

    $CompileArguments = @("--release", $Release, "-d", $OutputDirectory) + $ResolvedSources
    & javac @CompileArguments
    $CompilerExitCode = $LASTEXITCODE

    if ($CompilerExitCode -ne 0) {
        throw ("Compilation failed for lab: " + $Name)
    }

    $RunArguments = @("-cp", $OutputDirectory, $MainClass) + $ProgramArguments
    $ProgramOutput = (& java @RunArguments 2>&1 | Out-String)
    $ProgramExitCode = $LASTEXITCODE

    if ($ExpectRuntimeFailure) {
        if ($ProgramExitCode -eq 0) {
            throw ("Expected a non-zero runtime exit code for lab: " + $Name)
        }
        if (-not $ProgramOutput.Contains($ExpectedText)) {
            throw ("Expected runtime failure text was not found for lab: " + $Name)
        }
    }
    else {
        if ($ProgramExitCode -ne 0) {
            throw ("Application failed for lab: " + $Name + ". Output: " + $ProgramOutput)
        }
        if (-not $ProgramOutput.Contains($ExpectedText)) {
            throw ("Expected output was not found for lab: " + $Name + ". Output: " + $ProgramOutput)
        }
    }

    Write-Host $ProgramOutput.TrimEnd()
    Write-Host ("PASS: " + $Name) -ForegroundColor Green

    if ($InspectBytecode) {
        & javap -classpath $OutputDirectory -c $MainClass
        if ($LASTEXITCODE -ne 0) {
            throw ("javap inspection failed for lab: " + $Name)
        }
        Write-Host "PASS: bytecode inspection" -ForegroundColor Green
    }
}

try {
    foreach ($Tool in @("java", "javac", "javap")) {
        if (-not (Get-Command $Tool -ErrorAction SilentlyContinue)) {
            throw ($Tool + " was not found on PATH. Install/configure a full JDK.")
        }
    }

    New-Item -ItemType Directory -Force -Path $TempRoot | Out-Null

    Write-Section "Selected toolchain"
    & java --version
    & javac --version
    Write-Host ("Compile release target: Java " + $Release)

    Invoke-JavaLab -Name "01 Hello World" -Sources @("01-hello-world/src/com/example/helloworld/Main.java") -MainClass "com.example.helloworld.Main" -ExpectedText "Hello, Java!"

    Invoke-JavaLab -Name "02 Command Line Arguments" -Sources @("02-command-line-arguments/src/com/example/arguments/CommandLineArguments.java") -MainClass "com.example.arguments.CommandLineArguments" -ExpectedText "args[2] = Java" -ProgramArguments @("Chaitanya", "21", "Java")

    Invoke-JavaLab -Name "03 Packages and Classpath" -Sources @("03-packages-and-classpath/src/com/example/service/GreetingService.java", "03-packages-and-classpath/src/com/example/app/Application.java") -MainClass "com.example.app.Application" -ExpectedText "Hello from GreetingService."

    Invoke-JavaLab -Name "04 Class Initialization" -Sources @("04-class-initialization/src/com/example/initialization/InitializationOrderDemo.java") -MainClass "com.example.initialization.InitializationOrderDemo" -ExpectedText "9. Second Child object created"

    Invoke-JavaLab -Name "05 Bytecode Inspection" -Sources @("05-bytecode-inspection/src/com/example/bytecode/BytecodeDemo.java") -MainClass "com.example.bytecode.BytecodeDemo" -ExpectedText "Result: 42" -InspectBytecode $true

    Invoke-JavaLab -Name "06 Runtime Failure" -Sources @("06-runtime-failure/src/com/example/failure/RuntimeFailureDemo.java") -MainClass "com.example.failure.RuntimeFailureDemo" -ExpectedText "ArithmeticException" -ExpectRuntimeFailure $true

    Invoke-JavaLab -Name "07 Java Release Compatibility" -Sources @("07-java-release-compatibility/src/com/example/release/ReleaseTargetDemo.java") -MainClass "com.example.release.ReleaseTargetDemo" -ExpectedText "Compiled for the Java 21 release target."

    Write-Section "All Chapter 1 labs passed"
    Write-Host ("Every example compiled with --release " + $Release + ".") -ForegroundColor Green
}
finally {
    if (Test-Path -LiteralPath $TempRoot) {
        Remove-Item -LiteralPath $TempRoot -Recurse -Force
    }
}
