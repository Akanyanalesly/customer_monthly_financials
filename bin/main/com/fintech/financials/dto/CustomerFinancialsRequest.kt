package com.fintech.financials.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern

data class CustomerFinancialsRequest(

	@field:NotBlank(message = "msisdn is required")
	@field:Pattern(regexp = "^[0-9]{9,15}$", message = "msisdn must be 9-15 digits")
	val msisdn: String,

	// Optional — e.g. "2026-07". If omitted, all available months for the
	// msisdn are returned.
	val monthKey: String? = null
)
