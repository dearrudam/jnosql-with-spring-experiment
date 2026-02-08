package org.springframework.boot.jnosql.autoconfigure;

import org.eclipse.jnosql.communication.SettingsBuilder;

public interface SettingsBuilderCustomizer {

    void customize(SettingsBuilder builder);
}
