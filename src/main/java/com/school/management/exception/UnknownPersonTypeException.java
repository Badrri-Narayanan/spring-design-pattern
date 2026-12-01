package com.school.management.exception;

import java.io.Serial;

import lombok.experimental.StandardException;

@StandardException
public class UnknownPersonTypeException extends RuntimeException {
	@Serial
	private static final long serialVersionUID = 1L;
}
