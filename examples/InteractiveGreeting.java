// InteractiveGreeting.java
//
// Java 25 Interactive Example using IO class
// Run: java --enable-preview --source 25 InteractiveGreeting.java

void main() {
    IO.println("╔════════════════════════════════════════╗");
    IO.println("║     Interactive Greeting Example       ║");
    IO.println("╚════════════════════════════════════════╝");
    IO.println();
    
    // Using IO.readln() for input
    IO.print("What is your name? ");
    String name = IO.readln();
    
    IO.print("What is your favorite programming language? ");
    String language = IO.readln();
    
    IO.println();
    IO.println("Hello, " + name + "!");
    IO.println("Great choice with " + language + "!");
    
    if (language.toLowerCase().contains("java")) {
        IO.println("You're going to love Java 25's new features!");
    }
}
