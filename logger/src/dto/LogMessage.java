package dto;

import enums.LogLevelEnum;

public class LogMessage {
    private final String message;
    private final LogLevelEnum level;
    private final long timestamp;

    public LogMessage(String message, LogLevelEnum level, long timestamp) {
        this.message = message;
        this.level = level;
        this.timestamp = timestamp;
    }

    public LogLevelEnum getLevel() {
        return level;
    }

    public String getMessage() {
        return message;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
