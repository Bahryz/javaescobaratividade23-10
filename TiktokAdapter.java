public class TiktokAdapter implements GerenciadorMidiaSocial {
    private TikTokAPI tikTokApi;

    public TiktokAdapter(TikTokAPI tikTokApi) {
        this.tikTokApi = tikTokApi;
    }

    @Override
    public String postarConteudo(Conteudo conteudo, String plataforma) {
        // Adaptação: Pega apenas a URL da imagem (simulando ser um vídeo)
        tikTokApi.postarVideo(conteudo.getUrlImagem());
        return "Conteúdo postado com sucesso no " + plataforma;
    }
}