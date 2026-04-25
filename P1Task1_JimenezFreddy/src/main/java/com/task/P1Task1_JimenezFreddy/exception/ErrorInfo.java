package com.task.P1Task1_JimenezFreddy.exception;
import java.time.LocalDateTime;

public record ErrorInfo(String url, String message, LocalDateTime timestamp) {
}
