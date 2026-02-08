package org.eclipse.jnosql.mapping.semistructured;

import org.eclipse.jnosql.mapping.core.Converters;
import org.eclipse.jnosql.mapping.metadata.EntitiesMetadata;

public class SpringEntityConverterFactory extends DefaultEntityConverterFactory {

    public SpringEntityConverterFactory(EntitiesMetadata entities,
                                        Converters converters,
                                        ProjectorConverter projectorConverter) {
        super(entities, converters, projectorConverter);
    }

}
