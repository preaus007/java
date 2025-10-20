import java.util.HashSet;

public class Recursion {

  private static String removeDuplicates( String str ) {
    StringBuilder sb = new StringBuilder();
    
    boolean[] seen = new boolean[26];

    for( char ch : str.toCharArray() ) {
      if( !seen[ch - 'a'] ) {
        seen[ch - 'a'] = true;
        sb.append( ch );
      }
    }

    return sb.toString();
  }

  private static void printSubsequences( String str, int idx, String ans, HashSet< String > unq ) {
    
    if( idx == str.length() ) {
      if( !unq.contains(ans) ) {
        System.out.println( ans );
        unq.add( ans );
      } 
      return;
    }

    char ch = str.charAt( idx );

    printSubsequences( str, idx + 1, ans + ch, unq );
    
    printSubsequences( str, idx + 1, ans, unq );

  }

  private static String[] keypad = {" ", ".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"}; 

  private static void printKeypadCombination( String inp, int idx, String ans ) {

    if( idx == inp.length() ) {
      System.out.println( ans );
      return;
    }

    String mapping = keypad[inp.charAt(idx) - '0'];

    for( int i = 0; i < mapping.length(); i++ ) {
      printKeypadCombination( inp, idx + 1, ans + mapping.charAt( i ) );
    }

  }

  private static void printText( String inp, int idx, char start, int cnt, String ans ) {
    
    if ( idx == inp.length() ) {
        String mapping = keypad[start - '0'];
        int in = ( cnt - 1 ) % mapping.length(); 
        ans += mapping.charAt( in );
        System.out.println( ans );
        return;
    }

    char ch = inp.charAt( idx );

    if ( ch == start ) {
        printText( inp, idx + 1, start, cnt + 1, ans );
    } else {
        String mapping = keypad[start - '0'];
        int in = ( cnt - 1 ) % mapping.length();
        char p = mapping.charAt( in );
        printText( inp, idx + 1, ch, 1, ans + p );
    }
  }

  public static void main( String[] args ) {

    HashSet< String > unique = new HashSet< String >();
      
    String str = "2221166666664";
    printText(str, 1, str.charAt(0), 1, "");
  }

}