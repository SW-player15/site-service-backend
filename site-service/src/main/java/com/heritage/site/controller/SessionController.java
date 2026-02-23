package com.heritage.site.controller;

import com.heritage.site.dto.SessionResponse;
import com.heritage.site.model.Session;
import com.heritage.site.service.SessionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sessions")
@CrossOrigin
public class SessionController {

    private final SessionService sessionService;

    public SessionController(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @PostMapping("/start")
    public Session startSession(@RequestParam String firebaseUid,
                                @RequestParam Long monumentId) {
        return sessionService.startSession(firebaseUid, monumentId);
    }

    @PostMapping("/end")
    public SessionResponse endSession(@RequestParam String firebaseUid) {
        return sessionService.endSession(firebaseUid);
    }
}