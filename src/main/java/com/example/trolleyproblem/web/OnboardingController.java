package com.example.trolleyproblem.web;

import com.example.trolleyproblem.domain.AgeGroup;
import com.example.trolleyproblem.domain.Gender;
import com.example.trolleyproblem.dto.OnboardingRequest;
import com.example.trolleyproblem.exception.ApiException;
import com.example.trolleyproblem.service.SessionUtil;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/onboarding")
public class OnboardingController {

    @PostMapping
    public ResponseEntity<Void> onboard(@Valid @RequestBody OnboardingRequest request, HttpSession session) {
        Gender gender = Gender.fromCode(request.getGender());
        AgeGroup ageGroup = AgeGroup.fromCode(request.getAgeGroup());
        if (gender == null || ageGroup == null) {
            throw new ApiException("BAD_REQUEST", "성별/연령대 값이 올바르지 않습니다.", HttpStatus.BAD_REQUEST);
        }
        session.setAttribute(SessionUtil.ATTR_GENDER, gender);
        session.setAttribute(SessionUtil.ATTR_AGE_GROUP, ageGroup);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/reset")
    public ResponseEntity<Void> reset(HttpSession session) {
        session.removeAttribute(SessionUtil.ATTR_GENDER);
        session.removeAttribute(SessionUtil.ATTR_AGE_GROUP);
        return ResponseEntity.ok().build();
    }
}
