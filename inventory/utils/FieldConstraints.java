package inventory.utils;

import inventory.feature.annotation.FieldDisplayIgnore;

public class FieldConstraints {
    public boolean ignoreDisplayField(java.lang.reflect.Field field) {
        return field.isAnnotationPresent(FieldDisplayIgnore.class);

    }
}
