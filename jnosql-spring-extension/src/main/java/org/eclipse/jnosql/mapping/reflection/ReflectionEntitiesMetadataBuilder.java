package org.eclipse.jnosql.mapping.reflection;

import org.eclipse.jnosql.mapping.metadata.EntitiesMetadata;
import org.eclipse.jnosql.mapping.metadata.GroupEntityMetadata;


public class ReflectionEntitiesMetadataBuilder {

    public static EntitiesMetadata build(GroupEntityMetadata groupEntityMetadata) {
        DefaultEntitiesMetadata defaultEntitiesMetadata = new DefaultEntitiesMetadata(groupEntityMetadata);
        return defaultEntitiesMetadata;
    }

}
