import appender.ConsoleAppender;
import enums.LogLevelEnum;
import formatter.JsonFormatter;
import handler.LoggerHandlerConfiguration;
import logger.Logger;

public class Simulation {

   public static void main(String[] args){
       Logger log = Logger.getInstance();

       LoggerHandlerConfiguration.addAppenderToLogLevel(
               LogLevelEnum.INFO,
               new ConsoleAppender(new JsonFormatter())
       );

       LoggerHandlerConfiguration.addAppenderToLogLevel(
               LogLevelEnum.ERROR,
               new ConsoleAppender(new JsonFormatter())
       );

       log.info("This is an info log");
       log.error("This is an error log");

   }
}
