public class TwitterAdapter implements GerenciadorMidiaSocial {
    private TwitterAPI twitterApi;

    public TwitterAdapter(TwitterAPI twitterApi) {
        this.twitterApi = twitterApi;
    }

    @Override
    public String postarConteudo(Conteudo conteudo, String plataforma) {
        // 1. Pegamos o texto de dentro do objeto "conteudo"
        String textoParaTweetar = conteudo.getTexto();

        // 2. Usamos esse texto para chamar o método da API antiga
        twitterApi.tweetar(textoParaTweetar);

        // 3. Retornamos a mensagem de sucesso, como a interface exige
        return "Conteúdo postado com sucesso no " + plataforma;
    }
}