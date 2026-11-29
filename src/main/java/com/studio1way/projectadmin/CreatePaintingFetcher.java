package com.studio1way.projectadmin;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.studio1way.projectadmin.create.DerivativeGenerator;
import com.studio1way.projectadmin.create.PaintingCreator;
import com.studio1way.projectadmin.input.CreatePaintingInput;
import com.studio1way.studio1way.model.project.Painting;
import graphql.GraphqlErrorException;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;

public final class CreatePaintingFetcher implements DataFetcher<Painting> {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private final PaintingCreator creator;

    public CreatePaintingFetcher(DerivativeGenerator derivatives) {
        this.creator = new PaintingCreator(derivatives);
    }

    @Override
    public Painting get(DataFetchingEnvironment environment) {
        CreatePaintingInput input;
        try {
            input =
                OBJECT_MAPPER.convertValue(
                    environment.getArgument("input"),
                    CreatePaintingInput.class
                );
        } catch (IllegalArgumentException e) {
            throw GraphqlErrorException
                .newErrorException()
                .message("Invalid create input: " + e.getMessage())
                .build();
        }
        return creator.create(input);
    }
}
