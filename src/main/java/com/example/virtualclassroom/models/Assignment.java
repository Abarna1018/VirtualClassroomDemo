```java
package com.example.virtualclassroom.models;

import com.example.virtualclassroom.utils.LoggerUtil;

import java.util.logging.Logger;

public class Assignment {
    private static final Logger logger = LoggerUtil.getLogger(Assignment.class.getName());
    private final String details;

    public Assignment(String details) {
        this.details = details;
        logger.info("Created assignment: " + details);
    }

    public String getDetails() {
        return details;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Assignment assignment = (Assignment) o;
        return details.equals(assignment.details);
    }

    @Override
    public int hashCode() {
        return details.hashCode();
    }
}
```