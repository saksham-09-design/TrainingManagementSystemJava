package org.example.course;

import java.util.Date;

public class Sessions {
    Date sessionDT;
    String sessionTopic;

    public Sessions(Date sessionDT, String sessionTopic) {
        this.sessionDT = sessionDT;
        this.sessionTopic = sessionTopic;
    }

    public Date getSessionDT() {
        return sessionDT;
    }

    public void setSessionDT(Date sessionDT) {
        this.sessionDT = sessionDT;
    }

    public String getSessionTopic() {
        return sessionTopic;
    }

    public void setSessionTopic(String sessionTopic) {
        this.sessionTopic = sessionTopic;
    }
}
