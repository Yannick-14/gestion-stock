package inventory.utils;

import inventory.feature.annotation.FieldDisplayIgnore;
import inventory.feature.annotation.FieldTextarea;

import java.lang.reflect.Field;

public class FieldConstraints {
    public boolean ignoreDisplayField(Field field) {
        return field.isAnnotationPresent(FieldDisplayIgnore.class);
    }

    public boolean boolFieldTextarea(Field field) {
        return field.isAnnotationPresent(FieldTextarea.class);
    }

    public int getFieldTextareaHeight(Field field) {
        FieldTextarea annotation = field.getAnnotation(FieldTextarea.class);
        return annotation != null ? Math.max(annotation.height(), 60) : 100;
    }
}
