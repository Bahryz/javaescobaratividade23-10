// Main.java
public class Main {
    public static void main(String[] args) {
        // Criando as instâncias das APIs legadas
        TwitterAPI twitterAPI = new TwitterAPI();
        InstagramAPI instagramAPI = new InstagramAPI();
        LinkedInAPI linkedInAPI = new LinkedInAPI();
        TikTokAPI tikTokAPI = new TikTokAPI();

        // --- Criando os adapters para cada API ---
        GerenciadorMidiaSocial gerenciadorTwitter = new TwitterAdapter(twitterAPI);
        GerenciadorMidiaSocial gerenciadorInstagram = new InstagramAdapter(instagramAPI);
        GerenciadorMidiaSocial gerenciadorLinkedIn = new LinkedInAdapter(linkedInAPI);
        GerenciadorMidiaSocial gerenciadorTikTok = new TiktokAdapter(tikTokAPI);

        // --- Criando o conteúdo a ser postado ---
        Conteudo postagemTexto = new Conteudo("Olá mundo! Este é meu primeiro post unificado.", null);
        Conteudo postagemComImagem = new Conteudo("Olha essa paisagem incrível!", "http://imagem.com/paisagem.jpg");
        Conteudo postagemVideo = new Conteudo("Meu novo vídeo de dança!", "http://video.com/dancinha.mp4");

        // --- Usando a interface unificada para postar em todas as plataformas ---
        // Note que o nosso sistema principal só conhece o "gerenciador" e o "conteudo".
        // Ele não precisa saber os detalhes de cada API (tweetar, publicarFoto, etc.)

        System.out.println("### INICIANDO POSTAGENS ###\n");

        String statusTwitter = gerenciadorTwitter.postarConteudo(postagemTexto, "Twitter");
        System.out.println("Status: " + statusTwitter + "\n");

        String statusInstagram = gerenciadorInstagram.postarConteudo(postagemComImagem, "Instagram");
        System.out.println("Status: " + statusInstagram + "\n");

        String statusLinkedIn = gerenciadorLinkedIn.postarConteudo(postagemTexto, "LinkedIn");
        System.out.println("Status: " + statusLinkedIn + "\n");

        String statusTikTok = gerenciadorTikTok.postarConteudo(postagemVideo, "TikTok");
        System.out.println("Status: " + statusTikTok + "\n");
    }
}