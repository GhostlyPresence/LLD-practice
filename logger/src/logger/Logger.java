package logger;

import dto.LogMessage;
import enums.LogLevelEnum;
import handler.LogHandler;
import handler.LoggerHandlerConfiguration;

public class Logger {
    private static final Logger INSTANCE = new Logger();
    private final LogHandler handlerChain;

    public static Logger getInstance(){
        return INSTANCE;
    }

    private Logger(){
        handlerChain = LoggerHandlerConfiguration.build();
    }

    private void log(String message, LogLevelEnum level){
        LogMessage logMessage = new LogMessage(message,level,System.currentTimeMillis());
        handlerChain.handle(logMessage);
    }
    public void info(String message){
        log(message,LogLevelEnum.INFO);
    }

    public void error(String message){
        log(message,LogLevelEnum.ERROR);
    }
}
