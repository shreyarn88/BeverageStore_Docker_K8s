package de.uniba.dsg.jaxrs;

import de.uniba.dsg.jaxrs.controller.SwaggerController;
import de.uniba.dsg.jaxrs.models.validation.BadRequestResponseMapper;
import de.uniba.dsg.jaxrs.models.validation.ConstraintViolationResponseMapper;
import de.uniba.dsg.jaxrs.resources.BottleResource;
import de.uniba.dsg.jaxrs.resources.CrateResource;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.MediaType;

import java.util.HashSet;
import java.util.Set;

@ApplicationPath("/")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ExamplesApi extends Application {

    @Override
    public Set<Class<?>> getClasses() {
        final Set<Class<?>> resources = new HashSet<>();

        resources.add(BottleResource.class);
        resources.add(CrateResource.class);
        resources.add(SwaggerController.class);
        resources.add(BadRequestResponseMapper.class);
        resources.add(ConstraintViolationResponseMapper.class);

        return resources;
    }
}
