package highlighting.antlr;

import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.TerminalNode;

/// MiniJava Pretty Printer (minimal, stateful)
///
/// Requirements:
/// - Reproduce the whole program (comments and whitespaces are gone).
/// - Ignore whitespace from the input; instead, generate:
///     - indentation for class bodies and blocks,
///     - exactly one line per statement (lines ending in ';').
///
/// Simplification:
/// Everything that is not indentation or line breaks is printed as raw tokens (with a very simple
/// space heuristic). Expression and signature formatting is therefore not "nice", which is
/// acceptable for this exercise.
public final class PrettyPrinterVisitor extends MiniJavaBaseVisitor<Void> {

  private final StringBuilder out = new StringBuilder();
  private final int indentWidth;
  private int currentIndent = 0;
  private boolean atLineStart = true;

  // For simple spacing between tokens:
  private Token lastToken = null;

  public PrettyPrinterVisitor(int indentWidth) {
    this.indentWidth = Math.max(0, indentWidth);
  }

  public String result() {
    return out.toString();
  }

  @Override
  public Void visitCompilationUnit(MiniJavaParser.CompilationUnitContext ctx) {
    if (ctx.packageDecl() != null) {
      visit(ctx.packageDecl());
      nl();
      if (!ctx.importDecl().isEmpty() || !ctx.typeDecl().isEmpty()) nl();
    }

    for (int i = 0; i < ctx.importDecl().size(); i++) {
      visit(ctx.importDecl(i));
      nl();
    }

    if (!ctx.importDecl().isEmpty() && !ctx.typeDecl().isEmpty()) nl();

    for (int i = 0; i < ctx.typeDecl().size(); i++) {
      visit(ctx.typeDecl(i));
      if (!atLineStart) nl();
      if (i + 1 < ctx.typeDecl().size()) nl();
    }

    return null;
  }

  @Override
  public Void visitClassBody(MiniJavaParser.ClassBodyContext ctx) {
    if (!atLineStart) write(" ");
    writeln("{");
    currentIndent++;

    for (var declaration : ctx.classBodyDeclaration()) {
      visit(declaration);
      if (!atLineStart) nl();
    }

    currentIndent--;
    write("}");
    return null;
  }

  @Override
  public Void visitBlock(MiniJavaParser.BlockContext ctx) {
    if (!atLineStart) write(" ");
    writeln("{");
    currentIndent++;

    for (var statement : ctx.blockStatement()) {
      visit(statement);
      if (!atLineStart) nl();
    }

    currentIndent--;
    write("}");
    return null;
  }

  @Override
  public Void visitStatement(MiniJavaParser.StatementContext ctx) {
    if (ctx.block() != null) {
      visit(ctx.block());
      return null;
    }

    String first = ctx.getChild(0).getText();
    if ("if".equals(first)) {
      indent();
      write("if (");
      visit(ctx.expression());
      write(")");

      var thenStatement = ctx.statement(0);
      if (thenStatement.block() != null) {
        visit(thenStatement.block());
      } else {
        nl();
        currentIndent++;
        visit(thenStatement);
        currentIndent--;
      }

      if (ctx.statement().size() > 1) {
        nl();
        indent();
        write("else");

        var elseStatement = ctx.statement(1);
        if (elseStatement.block() != null) {
          visit(elseStatement.block());
        } else {
          nl();
          currentIndent++;
          visit(elseStatement);
          currentIndent--;
        }
      }
      return null;
    }

    if ("while".equals(first)) {
      indent();
      write("while (");
      visit(ctx.expression());
      write(")");

      var loopBody = ctx.statement(0);
      if (loopBody.block() != null) {
        visit(loopBody.block());
      } else {
        nl();
        currentIndent++;
        visit(loopBody);
        currentIndent--;
      }
      return null;
    }

    indent();
    visitChildren(ctx);
    nl();
    return null;
  }

  // ---------------- helper methods ----------------

  private void indent() {
    if (atLineStart) {
      out.repeat(" ", Math.max(0, indentWidth * currentIndent));
      atLineStart = false;
    }
  }

  private void write(String s) {
    if (s == null || s.isEmpty()) return;
    indent();
    out.append(s);
  }

  private void nl() {
    out.append('\n');
    atLineStart = true;
    lastToken = null;
  }

  private void writeln(String s) {
    write(s);
    nl();
  }

  // --------------- token output + basic spacing ---------------

  @Override
  public Void visitTerminal(TerminalNode node) {
    Token t = node.getSymbol();
    String text = t.getText();

    if (lastToken != null) {
      int prevType = lastToken.getType();
      int curType = t.getType();

      // Simple heuristic: insert a space between "word-like" tokens
      if (needsSpaceBetween(prevType, curType)) write(" ");
    }

    write(text);
    lastToken = t;
    return null;
  }

  private boolean needsSpaceBetween(int prevType, int curType) {
    return isWordLike(prevType) && isWordLike(curType);
  }

  private boolean isWordLike(int type) {
    return type == MiniJavaLexer.IDENTIFIER
        || type == MiniJavaLexer.STRING_LITERAL
        || type == MiniJavaLexer.CHAR_LITERAL
        || type == MiniJavaLexer.NULL
        || type == MiniJavaLexer.PACKAGE
        || type == MiniJavaLexer.IMPORT
        || type == MiniJavaLexer.CLASS
        || type == MiniJavaLexer.PUBLIC
        || type == MiniJavaLexer.PRIVATE
        || type == MiniJavaLexer.FINAL
        || type == MiniJavaLexer.RETURN
        || type == MiniJavaLexer.NEW
        || type == MiniJavaLexer.IF
        || type == MiniJavaLexer.ELSE
        || type == MiniJavaLexer.WHILE
        || type == MiniJavaLexer.EXTENDS
        || type == MiniJavaLexer.IMPLEMENTS;
  }
}
