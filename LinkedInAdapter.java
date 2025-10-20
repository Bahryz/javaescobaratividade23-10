public class LinkedInAdapter implements GerenciadorMidiaSocial {
    private LinkedInAPI linkedInApi;

    public LinkedInAdapter(LinkedInAPI linkedInApi) {
        this.linkedInApi = linkedInApi;
    }

    @Override
    public String postarConteudo(Conteudo conteudo, String plataforma) {
        // Adaptação: Usa o texto do conteúdo como corpo e gera um título simples
        String titulo = "Post Profissional"; // Poderia ser extraído do conteúdo também
        linkedInApi.submeterPost(titulo, conteudo.getTexto());
        return "Conteúdo postado com sucesso no " + plataforma;
    }
}