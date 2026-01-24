package com.ute.kiosk_ui.controller;

import lombok.Data;

@Data
public class RoomPowerDTO {
    private String Room;
    private Double Power;
    private String Time;
    private String Date;
    private Integer Hour;
}
