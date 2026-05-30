package handler;

import appender.LogAppender;
import enums.LogLevelEnum;

import java.util.ArrayList;
import java.util.List;

import dto.LogMessage;

public abstract class LogHandler {
    private LogHandler next;
    private final List<LogAppender> observers = new ArrayList<>();

    protected void subscribe(LogAppender appender){
        observers.add(appender);
    }

    protected void setNext(LogHandler next){
        this.next = next;
    }

    private void notifyAllObservers(LogMessage message){
        for(LogAppender observer : observers){
            observer.append(message);
        }
    }

    abstract boolean canHandle(LogLevelEnum level);

    public void handle(LogMessage message){
        if(canHandle(message.getLevel())){
            notifyAllObservers(message);
        }
        if(next != null){
            next.handle(message);
        }
    }


}
