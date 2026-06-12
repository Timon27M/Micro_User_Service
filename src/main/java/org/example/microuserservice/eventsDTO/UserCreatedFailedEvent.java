package org.example.microuserservice.eventsDTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserCreatedFailedEvent {

    private String sourceService;
    private String sourceTopic;
    private Integer sourcePartition;
    private Long sourceOffset;
    private Instant sourceTimestamp;

    private UUID userId;
    private String email;
    private String firstName;
    private String lastName;
    private String phone;

    private String errorType;
    private String errorMessage;
    private String errorStack;

    private Integer retryCount;
    private Integer maxRetryCount;
}