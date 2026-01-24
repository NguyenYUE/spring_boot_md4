package com.ute.kiosk_ui.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController   // ⚠️ QUAN TRỌNG
@RequestMapping("/api/power")
public class PowerApiController {

    @PostMapping("/batch")
    public ResponseEntity<String> receiveBatch(
            @RequestBody PowerBatchDTO body
    ) {

        System.out.println("Received size = " + body.getPowerData().size());

        body.getPowerData().forEach(d -> {
            System.out.println(
                    d.getRoom() + " | " +
                            d.getDate() + " | " +
                            d.getHour() + " | " +
                            d.getPower()
            );
        });

        return ResponseEntity.ok("OK");
    }
}
