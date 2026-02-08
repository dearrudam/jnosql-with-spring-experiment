package org.eclipse.jnosql.mapping.reflection.spi;

import org.eclipse.jnosql.mapping.metadata.GroupEntityMetadata;

public class ReflectionGroupEntityMetadataBuilder {

    public static GroupEntityMetadata groupEntityMetadata() {
        new ReflectionEntityMetadataExtension().scanEntitiesAndEmbeddableEntities();
        return new ReflectionEntityMetadataExtension.CDIGroupEntityMetadata();
    }

}
