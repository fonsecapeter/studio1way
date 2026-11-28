package com.studio1way.projectadmin.input;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record Project2DimensionInput(
    @NotNull @Positive Float height,
    @NotNull @Positive Float width
) {}
