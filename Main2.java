public class Main2{
	public static void main(String [] args){
		
static class CharacterPatternMap {
        private char character;
        private String[] pattern;

        
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        
        public char getCharacter() {
            return character;
        }

        
        public String[] getPattern() {
            return pattern;
        }
    }

    
    static String[] getOPattern() {
        return new String[]{
                " ***  ",
                "*   * ",
                "*   * ",
                "*   * ",
                "*   * ",
                "*   * ",
                " ***  "
        };
    }

    static String[] getPPattern() {
        return new String[]{
                "***** ",
                "*   * ",
                "*   * ",
                "***** ",
                "*     ",
                "*     ",
                "*     "
        };
    }

    static String[] getSPattern() {
        return new String[]{
                " *****",
                "*     ",
                "*     ",
                " **** ",
                "     *",
                "     *",
                "***** "
        };
    }

    public static void main(String[] args) {

        
        CharacterPatternMap[] letters = {
                new CharacterPatternMap('O', getOPattern()),
                new CharacterPatternMap('P', getPPattern()),
                new CharacterPatternMap('S', getSPattern())
        };

        String word = "OOPS";

        
        for (int row = 0; row < 7; row++) {
            StringBuilder line = new StringBuilder();

            for (char ch : word.toCharArray()) {
                for (CharacterPatternMap map : letters) {
                    if (map.getCharacter() == ch) {
                        line.append(map.getPattern()[row]);
                    }
                }
            }

            System.out.println(line);
        }
    }
}