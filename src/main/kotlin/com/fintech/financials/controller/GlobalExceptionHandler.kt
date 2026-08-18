package com.fintech.financials.controller

import com.fintech.financials.dto.ErrorResponse
import com.fintech.financials.exception.MsisdnNotFoundException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

	@ExceptionHandler(MsisdnNotFoundException::class)
	fun handleNotFound(ex: MsisdnNotFoundException): ResponseEntity<ErrorResponse> {
		val body = ErrorResponse(
			errorCode = "MSISDN_NOT_FOUND",
			message = ex.message ?: "MSISDN not found"
		)
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body)
	}

	@ExceptionHandler(MethodArgumentNotValidException::class)
	fun handleValidation(ex: MethodArgumentNotValidException): ResponseEntity<ErrorResponse> {
		val message = ex.bindingResult.fieldErrors
			.joinToString("; ") { "${it.field}: ${it.defaultMessage}" }
		val body = ErrorResponse(
			errorCode = "VALIDATION_ERROR",
			message = message
		)
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body)
	}

	@ExceptionHandler(Exception::class)
	fun handleGeneric(ex: Exception): ResponseEntity<ErrorResponse> {
		val body = ErrorResponse(
			errorCode = "INTERNAL_ERROR",
			message = "An unexpected error occurred"
		)
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body)
	}
}
