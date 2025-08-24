public class Demo02 {
    public static void main(String[] args) {
        Decoder audioDecoder = new AudioDecoder();
        Cache frameCache = new RedisCaching();
        Renderer renderer = new VideoRender();
        Player player = new Player(audioDecoder, renderer, frameCache);
        player.play(new byte[]{1, 2, 3, 4});
    }
}
