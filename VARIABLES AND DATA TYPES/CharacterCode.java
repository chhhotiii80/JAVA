 /* 
 char letter = 'A'; stores the character A.
 Java internally represents characters using Unicode values.
 The Unicode value of A is 65.
 int code = letter; automatically converts the character into its numerical value.
 The value 65 is displayed.
*/

class CharacterCode {
    public static void main (String[] args) {
        char letter = 'A';
        int code = letter;

        System.out.println ("Character: " + letter);
        System.out.println ("Unicode value: " + code);
    }
}
