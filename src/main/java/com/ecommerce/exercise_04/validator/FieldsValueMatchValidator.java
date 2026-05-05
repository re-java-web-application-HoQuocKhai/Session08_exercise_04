package com.ecommerce.exercise_04.validator;

import com.ecommerce.exercise_04.annotation.FieldsValueMatch;
import org.springframework.beans.BeanWrapperImpl;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class FieldsValueMatchValidator implements ConstraintValidator<FieldsValueMatch, Object> {

    private String field;
    private String fieldMatch;

    @Override
    public void initialize(FieldsValueMatch constraintAnnotation) {
        this.field = constraintAnnotation.field();
        this.fieldMatch = constraintAnnotation.fieldMatch();
    }

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        // Lấy giá trị của 2 trường thông qua BeanWrapperImpl (Reflection của Spring)
        Object fieldValue = new BeanWrapperImpl(value).getPropertyValue(field);
        Object fieldMatchValue = new BeanWrapperImpl(value).getPropertyValue(fieldMatch);

        // Xử lý an toàn: Kiểm tra NullPointerException
        if (fieldValue != null) {
            return fieldValue.equals(fieldMatchValue);
        } else {
            // Nếu cả hai đều null thì coi như bằng nhau (hợp lệ để check tiếp @NotNull nếu có)
            return fieldMatchValue == null;
        }
    }
}
