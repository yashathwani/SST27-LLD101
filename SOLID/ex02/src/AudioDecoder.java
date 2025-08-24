public class AudioDecoder implements Decoder {
    
    @Override
    public Frame decode(byte[] fileBytes) {
        // Audio decoding logic
        return new Frame(fileBytes);
    }
}
