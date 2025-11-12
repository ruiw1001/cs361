public class ParserDemo {

    public static void main(String[] args) {

        TokenStream tStream = new TokenStream("prog1.kay");

        ConcreteSyntax cSyntax = new ConcreteSyntax(tStream);
        Program p = cSyntax.program();

        System.out.println(p.display());
    }
}