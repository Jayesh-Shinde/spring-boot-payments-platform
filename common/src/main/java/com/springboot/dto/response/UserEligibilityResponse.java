package com.springboot.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserEligibilityResponse {
    private boolean eligibility;
    private String reason;

    public static UserEligibilityResponse eligibileResponse() {
        return new UserEligibilityResponse(true, null);
    }

    public static UserEligibilityResponse notEligibileResponse(String reason) {
        return new UserEligibilityResponse(false, reason);
    }
}
