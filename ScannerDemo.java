public class ScannerDemo {

    private static String toHex(String s) {
        StringBuilder sb = new StringBuilder();
        for (byte b : s.getBytes()) sb.append(String.format("%02x", b));
        return sb.toString();
    }

    private static final String file1 = "prog1.kay";

    public static void main(String[] args) {
        TokenStream ts = new TokenStream(file1);
        int counter = 1;

        while (!ts.isEndofFile()) {
            Token tk = ts.nextToken();
            if (tk == null) break;
            if ("EOF".equals(tk.getType())) break；

            String label = "Literal".equals(tk.getType()) ? "Literal" : "Other";
            String value = "Literal".equals(tk.getType()) ? tk.getValue() : toHex(tk.getValue());

            System.out.println("Token " + counter++ + " - Type: " + label + " - Value: " + value);
        }
    }
}