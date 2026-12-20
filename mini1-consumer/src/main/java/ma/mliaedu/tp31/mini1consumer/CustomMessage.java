package ma.mliaedu.tp31.mini1consumer;
import java.time.Instant;
public record CustomMessage(String messageId, String message, Instant messageDate) { }
