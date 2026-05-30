package handler;

import appender.LogAppender;
import enums.LogLevelEnum;

public class LoggerHandlerConfiguration {
    private static final LogHandler error = new ErrorHandler();
    private static final LogHandler info = new InfoHandler();

    public static LogHandler build(){
        info.setNext(error);
        error.setNext(null);

        return info;
    }

    public static void addAppenderToLogLevel(LogLevelEnum level, LogAppender appender){
        switch (level){
            case INFO -> info.subscribe(appender);
            case ERROR -> error.subscribe(appender);
        }
    }

}
