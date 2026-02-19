package com.fitness.activityservice.config;
import org.hibernate.type.descriptor.WrapperOptions;
import org.hibernate.type.descriptor.java.JavaType;
import org.hibernate.type.format.FormatMapper;
import tools.jackson.databind.ObjectMapper;

public class Jackson3FormatMapper implements FormatMapper {

    private final ObjectMapper objectMapper;

    public Jackson3FormatMapper(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public <T> T fromString(CharSequence charSequence, JavaType<T> javaType, WrapperOptions wrapperOptions) {
        try {
            // javaType.getJavaType() provides the actual Type (e.g., Map<String, Object>)
            return objectMapper.readValue(charSequence.toString(), 
                objectMapper.constructType(javaType.getJavaType()));
        } catch (Exception e) {
            throw new RuntimeException("Jackson 3 failed to deserialize JSON string", e);
        }
    }

    @Override
    public <T> String toString(T value, JavaType<T> javaType, WrapperOptions wrapperOptions) {
        try {
            return objectMapper.writeValueAsString(value);
        } catch (Exception e) {
            throw new RuntimeException("Jackson 3 failed to serialize object to JSON", e);
        }
    }
}
