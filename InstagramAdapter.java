public class InstagramAdapter implements GerenciadorMidiaSocial {
    private InstagramAPI instagramApi;

    public InstagramAdapter(InstagramAPI instagramApi) {
        this.instagramApi = instagramApi;
    }

    @Override
    public String postarConteudo(Conteudo conteudo, String plataforma) {
        // Adaptação: Pega a imagem e o texto do nosso objeto Conteudo
        instagramApi.publicarFoto(conteudo.getUrlImagem(), conteudo.getTexto());
        return "Conteúdo postado com sucesso no " + plataforma;
    }
}