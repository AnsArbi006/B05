package highlighting.antlr;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Token; // einzelnes Token aus dem Token-Stream, damit wir es später prüfen können

import highlighting.core.HighlightRegion;
import highlighting.core.SyntaxHighlighter;
import highlighting.presets.MiniJavaColours;

// This highlighter uses the ANTLR-generated MiniJavaLexer to turn the input text into a token
// stream. {@code collectMatches(String)} is the only method you need to implement: extract tokens
// of interest and map them to {@code HighlightRegions} using the colours from {@code
// MiniJavaColours}. Sorting, filtering of invalid regions, and conflict handling are performed by
// the base class {@code SyntaxHighlighter} via the template method {@code computeRegions(...)}.
public class AntlrTokenCollector extends SyntaxHighlighter {

  @Override
  public List<HighlightRegion> collectMatches(String text) {
    List<HighlightRegion> regions = new ArrayList<>();

    MiniJavaLexer lexer = new MiniJavaLexer(org.antlr.v4.runtime.CharStreams.fromString(text));
    CommonTokenStream tokenStream = new CommonTokenStream(lexer);
    tokenStream.fill();
    List<Token> tokens = tokenStream.getTokens();

    for (int i = 0; i < tokens.size(); i++) {
      Token token = tokens.get(i);
      if (token.getType() == Token.EOF) {
        continue;
      }

      int tokenType = token.getType();
      Color colour = null;

      if (tokenType == MiniJavaLexer.LINE_COMMENT) {
        colour = MiniJavaColours.LINE_COMMENT_COLOUR;
      } else if (tokenType == MiniJavaLexer.BLOCK_COMMENT) {
        colour = MiniJavaColours.BLOCK_COMMENT_COLOUR;
      } else if (tokenType == MiniJavaLexer.JAVADOC_COMMENT) {
        colour = MiniJavaColours.JAVADOC_COMMENT_COLOUR;
      } else if (tokenType == MiniJavaLexer.STRING_LITERAL) {
        colour = MiniJavaColours.STRING_LITERAL_COLOUR;
      } else if (tokenType == MiniJavaLexer.CHAR_LITERAL) {
        colour = MiniJavaColours.CHAR_LITERAL_COLOUR;
      } else if (tokenType == MiniJavaLexer.PACKAGE
          || tokenType == MiniJavaLexer.IMPORT
          || tokenType == MiniJavaLexer.CLASS
          || tokenType == MiniJavaLexer.PUBLIC
          || tokenType == MiniJavaLexer.PRIVATE
          || tokenType == MiniJavaLexer.FINAL
          || tokenType == MiniJavaLexer.RETURN
          || tokenType == MiniJavaLexer.NEW
          || tokenType == MiniJavaLexer.IF
          || tokenType == MiniJavaLexer.ELSE
          || tokenType == MiniJavaLexer.WHILE
          || tokenType == MiniJavaLexer.EXTENDS
          || tokenType == MiniJavaLexer.IMPLEMENTS
          || tokenType == MiniJavaLexer.NULL) {
        colour = MiniJavaColours.KEYWORD_COLOUR;
      } else if (tokenType == MiniJavaLexer.AT) {
        colour = MiniJavaColours.ANNOTATION_COLOUR;
      }

      if (colour != null) {
        int start = token.getStartIndex();
        int end = token.getStopIndex() + 1;
        regions.add(new HighlightRegion(start, end, colour));
      }

      // Bei Annotationen wird sowohl das '@' als auch der folgende Name markiert.
      if (tokenType == MiniJavaLexer.AT && i + 1 < tokens.size()) {
        Token next = tokens.get(i + 1);
        if (next.getType() == MiniJavaLexer.IDENTIFIER) {
          int start = next.getStartIndex();
          int end = next.getStopIndex() + 1;
          regions.add(new HighlightRegion(start, end, MiniJavaColours.ANNOTATION_COLOUR));
        }
      }
    }
    return regions;
  }
}
