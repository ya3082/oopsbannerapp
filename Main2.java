public class Main2{
	public static void main(String [] args){
		
    static String[] getOPattern() {
        return new String[]{
            String.join("", " ***  "),
            String.join("", "*   * "),
            String.join("", "*   * "),
            String.join("", "*   * "),
            String.join("", "*   * "),
            String.join("", "*   * "),
            String.join("", " ***  ")
        };
    }

    
    static String[] getPPattern() {
        return new String[]{
            String.join("", "***** "),
            String.join("", "*   * "),
            String.join("", "*   * "),
            String.join("", "***** "),
            String.join("", "*     "),
            String.join("", "*     "),
            String.join("", "*     ")
        };
    }

    
    static String[] getSPattern() {
        return new String[]{
            String.join("", " *****"),
            String.join("", "*     "),
            String.join("", "*     "),
            String.join("", " **** "),
            String.join("", "     *"),
            String.join("", "     *"),
            String.join("", "***** ")
        };
    }

    public static void main(String[] args) {

        String[] o = getOPattern();
        String[] p = getPPattern();
        String[] s = getSPattern();

        
        String[] banner = new String[7];
        for (int i = 0; i < 7; i++) {
            banner[i] = o[i] + o[i] + p[i] + s[i];
        }

        
        for (String line : banner) {
            System.out.println(line);
        }
    }
}