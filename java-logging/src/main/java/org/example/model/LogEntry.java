package org.example.model;

public class LogEntry {
    private final String timestamp;     // e.g., "2023-10-01T12:34:56"
    private final String userId;        // e.g., "user123"
    private final String action;        // e.g., "LOGIN", "LOGOUT", "DOWNLOAD"
    private final int dataSize; // Size of data in bytes, e.g., 1024

    public LogEntry(String timestamp, String userId, String action, int dataSize) {
        this.timestamp = timestamp;
        this.userId = userId;
        this.action = action;
        this.dataSize = dataSize;
    }

    public String getTimestamp() {
        return timestamp;
    }


    public String getUserId() {
        return userId;
    }

    public String getAction() {
        return action;
    }

    public int getDataSize() {
        return dataSize;
    }
}