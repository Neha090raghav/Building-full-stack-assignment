package com.example.demo.dto;



import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CommonRoomDTO {

    private UUID id;

    @NotBlank(message = "Common room type cannot be blank")
    private String commonType;

    @NotNull(message = "Room cannot be null")
    private RoomDTO room;

    public CommonRoomDTO() {}

    public CommonRoomDTO(UUID id, String commonType, RoomDTO room) {
        this.id = id;
        this.commonType = commonType;
        this.room = room;
    }


    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getCommonType() { return commonType; }
    public void setCommonType(String commonType) { this.commonType = commonType; }

    public RoomDTO getRoom() { return room; }
    public void setRoom(RoomDTO room) { this.room = room; }
}

