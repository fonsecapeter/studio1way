package com.studio1way.projectadmin.input;

import com.studio1way.studio1way.model.project.CeramicWare;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.util.List;

public record CreateCeramicWareInput(
    String id,
    @NotBlank String name,
    @NotBlank @Pattern(regexp = "\\d{4}(-\\d{2}(-\\d{2})?)?") String date,
    @NotBlank String description,
    @NotNull CeramicWare.ClayBody clayBody,
    @NotBlank String glaze,
    @Valid @NotNull Project3DimensionInput dimensions,
    List<@Valid ProjectLinkInput> links,
    @NotEmpty List<@Valid ProjectImageInput> images
) {}
