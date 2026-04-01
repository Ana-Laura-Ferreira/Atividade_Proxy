public class Main {
    public static void main (String[] args){
        Usuario u1 = new Usuario("Carlos", "PREMIUM");
        Usuario u2 = new Usuario("Ana", "BASICO");
        Usuario u3 = new Usuario("Marina", "PREMIUM");
        Usuario u4 = new Usuario("Pedro", "BASICO");
        Usuario u5 = new Usuario(null, null);

        Conteudo conteudo = new FilmePremiumProxy();

        conteudo.assistir(u1);
        conteudo.assistir(u2);
        conteudo.assistir(u3);
        conteudo.assistir(u4);
        conteudo.assistir(null);

    }
}
