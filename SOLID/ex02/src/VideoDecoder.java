public class VideoDecoder implements Decoder {
    
    @Override
    public Frame decode(byte[] fileBytes) {
        // Video decoding logic
        return new Frame(fileBytes);
    }
}
