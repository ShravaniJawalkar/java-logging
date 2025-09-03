package org.example.appenderconfig;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.AppenderBase;

public class CustomAppender extends AppenderBase<ILoggingEvent> {
    @Override
    protected void append(ILoggingEvent iLoggingEvent) {
       String event= iLoggingEvent.getFormattedMessage();
         sendToExternalService(event);
    }

    private void sendToExternalService(String event){
        //logic to send log to external service
        System.out.println(event);
    }
}
