// CompactHelloWorld.java
// 
// Java 25 Compact Source File Example (JEP 512)
// 
// This file demonstrates the new compact syntax.
// Run directly with: java --enable-preview --source 25 CompactHelloWorld.java
//
// Note: This is the most compact form - no class declaration needed!
// The compiler creates an implicit class for you.

void main() {
    IO.println("╔════════════════════════════════════════╗");
    IO.println("║  Welcome to Java 25 Compact Syntax!    ║");
    IO.println("╚════════════════════════════════════════╝");
    IO.println();
    
    // No class declaration needed!
    IO.println("✓ No 'public class HelloWorld' required");
    
    // No static modifier needed!
    IO.println("✓ No 'public static void main(String[] args)' required");
    
    // Using IO class from java.lang
    IO.println("✓ Using IO.println() instead of System.out.println()");
    
    IO.println();
    IO.println("This is perfect for:");
    IO.println("  • Learning Java");
    IO.println("  • Quick scripts");
    IO.println("  • Prototypes");
    IO.println("  • Teaching");
    
    IO.println();
    IO.println("Try it yourself!");
    IO.println("  java --enable-preview --source 25 CompactHelloWorld.java");
}
