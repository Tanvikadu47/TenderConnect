package com.Tender.Dtos;

import java.time.LocalDateTime;

public record ErrorResponse(LocalDateTime errorTime , String errorMessage) {

}
