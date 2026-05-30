package formatter;

import dto.LogMessage;

public interface LogFormatter {
    String format(LogMessage message);
}
