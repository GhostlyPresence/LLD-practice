package handler;

import enums.LogLevelEnum;

public class ErrorHandler extends LogHandler {

    @Override
    boolean canHandle(LogLevelEnum level) {
        return level == LogLevelEnum.ERROR;
    }
}
