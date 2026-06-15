package highlighting;

import java.util.Scanner;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import highlighting.antlr.*;
import highlighting.core.SyntaxHighlighter;
import highlighting.presets.Texts;
import highlighting.regex.*;
import highlighting.ui.EditorUI;

public class Main {

  private static final String PRETTY_PRINT_DEMO_TEXT =
      """
      package demo;

      public class Example {
        private String value;
        private String next;

        public void run(String input) {
          while (input) {
            if (value == null) {
              value = "start";
            } else {
              {
                next = input;
              }
            }
            return;
          }
        }
      }
      """;

  public static void main(String... args) {
    if (args.length > 0 && "--pretty-print".equals(args[0])) {
      runPrettyPrinterDemo();
      return;
    }

    // Phase I: RegexHighlighter
    SyntaxHighlighter regex = new RegexHighlighter();

    // Phase II: ScanningHighlighter
    SyntaxHighlighter scanning = new ScanningHighlighter();

    // Phase III: AntlrTokenCollector (tokenbasiert)
    SyntaxHighlighter antlrToken = new AntlrTokenCollector();

    // and go ...
    EditorUI.show(Texts.START_TEXT, regex);
    EditorUI.show(Texts.START_TEXT, scanning);
    EditorUI.show(Texts.START_TEXT, antlrToken);
  }

  private static void runPrettyPrinterDemo() {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Wie viele Leerzeichen pro Einrückstufe? ");

    int indentWidth;
    try {
      indentWidth = Integer.parseInt(scanner.nextLine().trim());
    } catch (NumberFormatException e) {
      indentWidth = 2;
      System.out.println("Ungültige Eingabe, benutze 2 Leerzeichen.");
    }

    MiniJavaLexer lexer = new MiniJavaLexer(CharStreams.fromString(PRETTY_PRINT_DEMO_TEXT));
    CommonTokenStream tokenStream = new CommonTokenStream(lexer);
    MiniJavaParser parser = new MiniJavaParser(tokenStream);
    MiniJavaParser.CompilationUnitContext tree = parser.compilationUnit();

    PrettyPrinterVisitor visitor = new PrettyPrinterVisitor(indentWidth);
    visitor.visit(tree);

    System.out.println();
    System.out.println("--- Pretty Printed MiniJava ---");
    System.out.println(visitor.result());
  }
}
