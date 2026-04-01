public class FilmePremiumProxy implements Conteudo{
    private final FilmePremium filmePremium;
    public FilmePremiumProxy(){
        this.filmePremium = new FilmePremium();
    }
    @Override
    public void assistir(Usuario usuario){
        if (usuario != null) {
            if (usuario.getPlano() == "PREMIUM") {
                System.out.println("Acesso liberado para" + usuario.getNome());
                filmePremium.assistir(usuario);
            } else {
                System.out.println("Acesso Negado para " + usuario.getNome() + " Conteúdo disponível apenas para usuários PREMIUM");
            }
        } else{
            throw new IllegalArgumentException("Usuário Inválido");
        }
    }
}
