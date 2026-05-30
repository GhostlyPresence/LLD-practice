package appender;

import dto.LogMessage;

public interface LogAppender {
    void append(LogMessage message);
}
