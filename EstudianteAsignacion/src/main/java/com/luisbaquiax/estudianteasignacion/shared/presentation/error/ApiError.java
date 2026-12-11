package com.luisbaquiax.estudianteasignacion.shared.presentation.error;

import java.time.Instant;
import java.util.List;

public record ApiError(
        Instant timestamp,
        int status,
        String error,
        String code,
        String message,
        String path,
        List<Detail> details) {
    public record Detail(String field, String message) {
    }
}
