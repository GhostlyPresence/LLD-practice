package formatter;
import dto.LogMessage;

import java.util.Date;

public class JsonFormatter implements LogFormatter {
    @Override
    public String format(LogMessage logMessage) {

        return "{ timestamp: " +
                new Date(logMessage.getTimestamp()) +
                " , " +
                "level: " +
                logMessage.getLevel().name() +
                " , " +
                "message: " +
                logMessage.getMessage() +
                " }";

    }
}
