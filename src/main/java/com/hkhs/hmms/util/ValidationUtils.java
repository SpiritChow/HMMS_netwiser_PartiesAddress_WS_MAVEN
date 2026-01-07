package com.hkhs.hmms.util;

import java.util.Iterator;
import java.util.Set;

import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;

import org.hibernate.validator.HibernateValidator;

import com.hkhs.hmms.util.Result;
import com.hkhs.hmms.util.ResultBuilder;

public class ValidationUtils {

	public static Validator getValidator() {
		return validator;
	}

	static Validator validator;
	static {
		ValidatorFactory validatorFactory = Validation.byProvider(HibernateValidator.class).configure()
				.buildValidatorFactory();
		validator = validatorFactory.getValidator();
	}

	public static <T> String validate(T t) {
		Set<ConstraintViolation<T>> violations = validator.validate(t);
		if (violations != null) {
			Iterator<ConstraintViolation<T>> iterator = violations.iterator();
			StringBuffer sb = new StringBuffer();
			while (iterator.hasNext()) {
				ConstraintViolation<T> constraintViolation = iterator.next();
				sb.append(constraintViolation.getPropertyPath().toString()).append(" ")
						.append(constraintViolation.getMessage()).append(". ");
			}
			return ResultBuilder.buildResult(Result.ERROR_CODE_INVALID, sb.toString()).toString();
		}
		return "";
	}

	public static <T> String getVlidateMsg(Set<ConstraintViolation<T>> violations) {
		if (violations != null) {
			Iterator<ConstraintViolation<T>> iterator = violations.iterator();
			StringBuffer sb = new StringBuffer();
			while (iterator.hasNext()) {
				ConstraintViolation<T> constraintViolation = iterator.next();
				sb.append(constraintViolation.getPropertyPath().toString()).append(" : ")
						.append(constraintViolation.getMessage()).append("; ");
			}
			return sb.toString();
		}
		return "";
	}
} 