package com.studio1way.projectadmin;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.studio1way.projectadmin.create.CeramicWareCreator;
import com.studio1way.projectadmin.create.DerivativeGenerator;
import com.studio1way.projectadmin.input.CreateCeramicWareInput;
import com.studio1way.studio1way.model.project.CeramicWare;
import graphql.GraphqlErrorException;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;

public final class CreateCeramicWareFetcher implements DataFetcher<CeramicWare> {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private final CeramicWareCreator creator;

    public CreateCeramicWareFetcher(DerivativeGenerator derivatives) {
        this.creator = new CeramicWareCreator(derivatives);
    }

    @Override
    public CeramicWare get(DataFetchingEnvironment environment) {
        CreateCeramicWareInput input;
        try {
            input =
                OBJECT_MAPPER.convertValue(
                    environment.getArgument("input"),
                    CreateCeramicWareInput.class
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
