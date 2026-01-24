package com.ute.kiosk_ui.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final RestTemplate restTemplate;

    // FastAPI chạy ở đây
    private static final String FAST_API_BASE = "http://127.0.0.1:9000";

    public AiController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /* ===============================
       ▶ START AI
    =============================== */
    @PostMapping("/start")
    public ResponseEntity<?> startAI() {

        // ✅ VẪN LÀ FRONTEND GỌI TỚI
        System.out.println("🔥 AI START CALLED FROM FRONTEND");

        // ✅ FORWARD SANG FASTAPI
        restTemplate.postForObject(
                FAST_API_BASE + "/start",
                null,
                String.class
        );

        return ResponseEntity.ok().build();
    }

    /* ===============================
       ⏹ STOP AI
    =============================== */
    @PostMapping("/stop")
    public ResponseEntity<?> stopAI() {

        System.out.println("🔥 AI STOP CALLED FROM FRONTEND");

        restTemplate.postForObject(
                FAST_API_BASE + "/stop",
                null,
                String.class
        );

        return ResponseEntity.ok().build();
    }

    /* ===============================
       🔁 GET AI STATE  (QUAN TRỌNG)
    =============================== */
    @GetMapping("/state")
    public ResponseEntity<?> getAiState() {

        try {
            // 👉 LẤY STATE THẬT TỪ FASTAPI
            Object state = restTemplate.getForObject(
                    FAST_API_BASE + "/state",
                    Object.class
            );

            // 👉 TRẢ NGUYÊN JSON VỀ FRONTEND
            return ResponseEntity.ok(state);

        } catch (Exception e) {
            System.err.println("❌ AI BACKEND NOT REACHABLE");
            return ResponseEntity
                    .status(503)
                    .body("{\"device_state\":\"IDLE\"}");
        }
    }
}
