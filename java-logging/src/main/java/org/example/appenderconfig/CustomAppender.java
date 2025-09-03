package org.example.appenderconfig;

import org.apache.logging.log4j.core.Appender;
import org.apache.logging.log4j.core.Filter;
import org.apache.logging.log4j.core.Layout;
import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.appender.AbstractAppender;
import org.apache.logging.log4j.core.config.plugins.Plugin;
import org.apache.logging.log4j.core.config.plugins.PluginBuilderAttribute;
import org.apache.logging.log4j.core.config.plugins.PluginBuilderFactory;
import org.apache.logging.log4j.core.config.plugins.PluginElement;

import java.io.Serializable;

@Plugin(
        name = "CustomAppender",
        category = "core",
        elementType = Appender.ELEMENT_TYPE,
        printObject = true
)
public class CustomAppender extends AbstractAppender {

    protected CustomAppender(String name, Filter filter, Layout<? extends Serializable> layout, Boolean ignoreExceptions) {
        super(name, filter, layout, ignoreExceptions);
    }

    @Override
    public void append(LogEvent event) {
        sendEvent(event.getMessage().getFormattedMessage());
    }

    private void sendEvent(String message) {
        // Logic to send the log message to an external system
        System.out.println("Sending log message to external system: " + message);
    }

    @PluginBuilderFactory
    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder implements org.apache.logging.log4j.core.util.Builder<CustomAppender> {
        @PluginBuilderAttribute
        private String name;
        @PluginBuilderAttribute
        private boolean ignoreExceptions = true;
        @PluginElement("PatternLayout")
        private Layout<? extends Serializable> layout;
        @PluginElement("Filter")
        private Filter filter;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder ignoreExceptions(boolean ignoreExceptions) {
            this.ignoreExceptions = ignoreExceptions;
            return this;
        }


        public Builder layout(Layout<? extends Serializable> layout) {
            this.layout = layout;
            return this;
        }


        public Builder filter(Filter filter) {
            this.filter = filter;
            return this;
        }

        @Override
        public CustomAppender build() {
            return new CustomAppender(name, filter, layout, ignoreExceptions);
        }
    }

}
