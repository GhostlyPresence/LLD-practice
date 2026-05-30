package handler;

import enums.LogLevelEnum;

public class InfoHandler extends LogHandler {
    @Override
    boolean canHandle(LogLevelEnum level) {
        return level == LogLevelEnum.INFO;
    }
}
